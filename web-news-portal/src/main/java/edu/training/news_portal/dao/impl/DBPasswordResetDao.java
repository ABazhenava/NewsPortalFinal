package edu.training.news_portal.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Optional;
import edu.training.news_portal.dao.DaoException;
import edu.training.news_portal.dao.PasswordResetDao;
import edu.training.news_portal.dao.pool.ConnectionPool;

public class DBPasswordResetDao implements PasswordResetDao {

	private final ConnectionPool pool = ConnectionPool.getInstance();

	private static final String INSERT_TOKEN_SQL = "INSERT INTO password_reset_tokens (user_id, token, expiry_date) VALUES (?, ?, ?)";

	private static final String FIND_USER_BY_TOKEN_SQL = "SELECT user_id FROM password_reset_tokens WHERE token = ? AND used = FALSE AND expiry_date > NOW()";

	private static final String MARK_TOKEN_USED_SQL = "UPDATE password_reset_tokens SET used = TRUE WHERE token = ?";

	private static final String DELETE_EXPIRED_TOKENS_SQL = "DELETE FROM password_reset_tokens WHERE expiry_date < NOW() OR used = TRUE";

	@Override
	public void saveToken(int userId, String token, LocalDateTime expiryDate) throws DaoException {
		System.out.println("=== DBPasswordResetDao.saveToken() ===");
		System.out.println("userId: " + userId);
		System.out.println("token: " + token);
		System.out.println("expiryDate: " + expiryDate);

		try (Connection conn = pool.takeConnection(); PreparedStatement ps = conn.prepareStatement(INSERT_TOKEN_SQL)) {

			ps.setInt(1, userId);
			ps.setString(2, token);
			ps.setTimestamp(3, Timestamp.valueOf(expiryDate));
			ps.executeUpdate();

			System.out.println("Токен успешно сохранен");

		} catch (SQLException e) {
			throw new DaoException("Ошибка при сохранении токена сброса пароля", e);
		}
	}

	@Override
	public Optional<Integer> findUserIdByToken(String token) throws DaoException {
		System.out.println("=== DBPasswordResetDao.findUserIdByToken() ===");
		System.out.println("token: " + token);

		try (Connection conn = pool.takeConnection();
				PreparedStatement ps = conn.prepareStatement(FIND_USER_BY_TOKEN_SQL)) {

			ps.setString(1, token);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					int userId = rs.getInt("user_id");
					System.out.println("Найден userId: " + userId);
					return Optional.of(userId);
				}
			}

			System.out.println("Токен не найден или истек");
			return Optional.empty();

		} catch (SQLException e) {
			throw new DaoException("Ошибка при поиске пользователя по токену", e);
		}
	}

	@Override
	public void markTokenAsUsed(String token) throws DaoException {
		System.out.println("=== DBPasswordResetDao.markTokenAsUsed() ===");
		System.out.println("token: " + token);

		try (Connection conn = pool.takeConnection();
				PreparedStatement ps = conn.prepareStatement(MARK_TOKEN_USED_SQL)) {

			ps.setString(1, token);
			int updated = ps.executeUpdate();
			System.out.println("Обновлено строк: " + updated);

		} catch (SQLException e) {
			throw new DaoException("Ошибка при отметке токена как использованного", e);
		}
	}

	@Override
	public void deleteExpiredTokens() throws DaoException {
		System.out.println("=== DBPasswordResetDao.deleteExpiredTokens() ===");

		try (Connection conn = pool.takeConnection();
				PreparedStatement ps = conn.prepareStatement(DELETE_EXPIRED_TOKENS_SQL)) {

			int deleted = ps.executeUpdate();
			System.out.println("Удалено просроченных/использованных токенов: " + deleted);

		} catch (SQLException e) {
			throw new DaoException("Ошибка при удалении просроченных токенов", e);
		}
	}
}
