package edu.training.news_portal.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import org.mindrot.jbcrypt.BCrypt;

import edu.training.news_portal.beans.RegistrationInfo;
import edu.training.news_portal.beans.User;
import edu.training.news_portal.dao.DaoException;
import edu.training.news_portal.dao.DaoRuntimeException;
import edu.training.news_portal.dao.UserDao;
import edu.training.news_portal.dao.pool.ConnectionPool;


public class DBUserDao implements UserDao {

	private final ConnectionPool pool = ConnectionPool.getInstance();

	private static final String CHECK_USER_SQL = "SELECT u.id, u.email, u.password, u.role_id, u.user_status_id, ud.name, ud.surname "
			+ "FROM users u " + "LEFT JOIN user_details ud ON u.id = ud.users_id " + "WHERE u.email = ?";

	private static final String FIND_BY_EMAIL_SQL = "SELECT u.id, u.email, u.role_id, u.user_status_id, ud.name, ud.surname "
			+ "FROM users u " + "LEFT JOIN user_details ud ON u.id = ud.users_id " + "WHERE u.email = ?";

	private static final String FIND_BY_ID_SQL = "SELECT u.id, u.email, u.role_id, u.user_status_id, ud.name, ud.surname "
			+ "FROM users u " + "LEFT JOIN user_details ud ON u.id = ud.users_id " + "WHERE u.id = ?";

	private static final String INSERT_USER_SQL = "INSERT INTO users (email, password, role_id, user_status_id) VALUES (?, ?, ?, ?)";

	private static final String INSERT_USER_DETAILS_SQL = "INSERT INTO user_details (users_id, name, surname) VALUES (?, ?, ?)";

	private static final String PROMOTE_TO_REPORTER_SQL = "UPDATE users SET role_id = ? WHERE id = ?";

	private static final String CHECK_ADMIN_SQL = "SELECT 1 FROM users WHERE id = ? AND role_id = ?";

	private static final String CHECK_REPORTER_SQL = "SELECT 1 FROM authors WHERE news_id = ? AND users_id = ?";

	private static final String UPDATE_PASSWORD_SQL = "UPDATE users SET password = ? WHERE id = ?";

	private static final String UPDATE_PROFILE_SQL = "UPDATE user_details ud JOIN users u ON u.id = ud.users_id "
			+ "SET ud.name = ?, ud.surname = ?, u.email = ? " + "WHERE u.id = ?";

	private static final String CHECK_PASSWORD_SQL = "SELECT password FROM users WHERE id = ?";

	@Override
	public Optional<User> checkControl(String email, String password) throws DaoException {
		try (Connection connection = pool.takeConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(CHECK_USER_SQL)) {

			preparedStatement.setString(1, email);
			try (ResultSet rs = preparedStatement.executeQuery()) {
				if (!rs.next()) {
					return Optional.empty();
				}
				if (!checkPassword(rs, password)) {
					return Optional.empty();
				}
				return mapRowToUser(rs);
			}
		} catch (SQLException e) {
			throw new DaoException("Ошибка при проверке пользователя", e);
		}
	}

	@Override
	public Optional<User> findByEmail(String email) throws DaoException {
		try (Connection connection = pool.takeConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(FIND_BY_EMAIL_SQL)) {

			preparedStatement.setString(1, email);
			try (ResultSet rs = preparedStatement.executeQuery()) {
				if (rs.next()) {
					return mapRowToUser(rs);
				}
				return Optional.empty();
			}
		} catch (SQLException e) {
			throw new DaoException("Ошибка при поиске пользователя по email", e);
		}
	}

	@Override
	public Optional<User> findById(int userId) throws DaoException {
		try (Connection connection = pool.takeConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(FIND_BY_ID_SQL)) {

			preparedStatement.setInt(1, userId);
			try (ResultSet rs = preparedStatement.executeQuery()) {
				if (rs.next()) {
					return mapRowToUser(rs);
				}
				return Optional.empty();
			}
		} catch (SQLException e) {
			throw new DaoException("Ошибка при поиске пользователя по ID", e);
		}
	}

	@Override
	public boolean registration(RegistrationInfo regInfo) throws DaoException {
		Connection connection = null;

		try {
			connection = pool.takeConnection();
			connection.setAutoCommit(false);

			String hashedPassword = hashPassword(regInfo.getPassword());
			int userId = insertUser(connection, regInfo, hashedPassword);
			insertUserDetails(connection, userId, regInfo);
			connection.commit();
			return true;

		} catch (SQLException e) {
			rollbackQuietly(connection);
			throw new DaoException("Ошибка при регистрации пользователя: " + e.getMessage(), e);
		} finally {
			if (connection != null) {
				try {
					connection.setAutoCommit(true);
					connection.close();
				} catch (SQLException e) {
					throw new DaoException("Ошибка при закрытии соединения", e);
				}
			}
		}
	}

	@Override
	public void promoteFromUserToReporter(int userId) throws DaoException {
		if (userId <= 0) {
			throw new DaoException("Некорректный ID пользователя");
		}

		try (Connection connection = pool.takeConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(PROMOTE_TO_REPORTER_SQL)) {

			preparedStatement.setInt(1, 2); // role_id = 2 (reporter)
			preparedStatement.setInt(2, userId);

			int updatedRows = preparedStatement.executeUpdate();
			if (updatedRows == 0) {
				throw new DaoException("Пользователь с id = " + userId + " не найден");
			}

		} catch (SQLException e) {
			throw new DaoException("Ошибка при повышении пользователя до репортера", e);
		}
	}

	@Override
	public boolean isRoleAdmin(int userId) throws DaoException {
		try (Connection connection = pool.takeConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(CHECK_ADMIN_SQL)) {

			preparedStatement.setInt(1, userId);
			preparedStatement.setInt(2, 1); // role_id = 1 (admin)

			try (ResultSet rs = preparedStatement.executeQuery()) {
				return rs.next();
			}
		} catch (SQLException e) {
			throw new DaoException("Ошибка при проверке прав администратора", e);
		}
	}

	@Override
	public boolean isRoleReporter(int userId, int newsId) throws DaoException {
		try (Connection connection = pool.takeConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(CHECK_REPORTER_SQL)) {

			preparedStatement.setInt(1, newsId);
			preparedStatement.setInt(2, userId);

			try (ResultSet rs = preparedStatement.executeQuery()) {
				return rs.next();
			}
		} catch (SQLException e) {
			throw new DaoException("Ошибка при проверке прав репортера для новости", e);
		}
	}

	@Override
	public void updatePassword(int userId, String newPassword) throws DaoException {
		if (userId <= 0) {
			throw new DaoException("Некорректный ID пользователя");
		}

		String hashedPassword = hashPassword(newPassword);

		try (Connection connection = pool.takeConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_PASSWORD_SQL)) {

			preparedStatement.setString(1, hashedPassword);
			preparedStatement.setInt(2, userId);

			int updatedRows = preparedStatement.executeUpdate();
			if (updatedRows == 0) {
				throw new DaoException("Пользователь с id = " + userId + " не найден");
			}

		} catch (SQLException e) {
			throw new DaoException("Ошибка при обновлении пароля пользователя", e);
		}
	}

	@Override
	public void updateProfile(int userId, String name, String surname, String email) throws DaoException {
		if (userId <= 0) {
			throw new DaoException("Некорректный ID пользователя");
		}

		try (Connection connection = pool.takeConnection();
				PreparedStatement ps = connection.prepareStatement(UPDATE_PROFILE_SQL)) {

			ps.setString(1, name);
			ps.setString(2, surname);
			ps.setString(3, email);
			ps.setInt(4, userId);

			int updated = ps.executeUpdate();
			if (updated == 0) {
				throw new DaoException("Пользователь с id = " + userId + " не найден");
			}

		} catch (SQLException e) {
			throw new DaoException("Ошибка обновления профиля пользователя", e);
		}
	}

	@Override
	public boolean checkPassword(int userId, String password) throws DaoException {
		try (Connection connection = pool.takeConnection();
				PreparedStatement ps = connection.prepareStatement(CHECK_PASSWORD_SQL)) {

			ps.setInt(1, userId);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					String storedPassword = rs.getString("password");
					return BCrypt.checkpw(password, storedPassword);
				}
				return false;
			}

		} catch (SQLException e) {
			throw new DaoException("Ошибка проверки пароля пользователя", e);
		}
	}

	private boolean checkPassword(ResultSet rs, String password) {
		try {
			String storedPassword = rs.getString("password");
			if (storedPassword == null || password == null) {
				return false;
			}
			return BCrypt.checkpw(password, storedPassword);
		} catch (SQLException e) {
			throw new DaoRuntimeException("Ошибка при получении пароля из ResultSet", e);
		}
	}

	private String hashPassword(String password) {
		return BCrypt.hashpw(password, BCrypt.gensalt(12));
	}

	private int insertUser(Connection connection, RegistrationInfo regInfo, String hashedPassword)
			throws SQLException, DaoException {
		try (PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USER_SQL,
				PreparedStatement.RETURN_GENERATED_KEYS)) {

			preparedStatement.setString(1, regInfo.getEmail());
			preparedStatement.setString(2, hashedPassword);
			preparedStatement.setInt(3, 3); // role_id = 3 (обычный пользователь)
			preparedStatement.setInt(4, 1); // user_status_id = 1 (активный)

			int affectedRows = preparedStatement.executeUpdate();
			if (affectedRows == 0) {
				throw new DaoException("Не удалось добавить пользователя");
			}

			try (ResultSet rs = preparedStatement.getGeneratedKeys()) {
				if (!rs.next()) {
					throw new DaoException("Не удалось получить ID пользователя");
				}
				return rs.getInt(1);
			}
		}
	}

	private void insertUserDetails(Connection connection, int userId, RegistrationInfo regInfo) throws SQLException {
		try (PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USER_DETAILS_SQL)) {
			preparedStatement.setInt(1, userId);
			preparedStatement.setString(2, regInfo.getName());
			preparedStatement.setString(3, regInfo.getSurname());
			preparedStatement.executeUpdate();
		}
	}

	private void rollbackQuietly(Connection connection) {
		if (connection != null) {
			try {
				connection.rollback();
			} catch (SQLException ex) {
				System.err.println("Ошибка отката транзакции: " + ex.getMessage());
			}
		}
	}

	private Optional<User> mapRowToUser(ResultSet rs) throws SQLException {
		User user = new User();
		user.setId(rs.getInt("id"));
		user.setEmail(rs.getString("email"));

		try {
			user.setName(rs.getString("name") != null ? rs.getString("name") : "");
		} catch (SQLException e) {
			user.setName("");
		}
		try {
			user.setSurname(rs.getString("surname") != null ? rs.getString("surname") : "");
		} catch (SQLException e) {
			user.setSurname("");
		}

		user.setRoleId(rs.getInt("role_id"));
		user.setStatusId(rs.getInt("user_status_id"));

		return Optional.of(user);
	}
}
