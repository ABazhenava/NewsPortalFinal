package edu.training.news_portal.dao.impl;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import edu.training.news_portal.beans.News;
import edu.training.news_portal.dao.DaoException;
import edu.training.news_portal.dao.DaoRuntimeException;
import edu.training.news_portal.dao.NewsDao;
import edu.training.news_portal.dao.pool.ConnectionPool;

public class DBNewsDao implements NewsDao {

	private final ConnectionPool pool = ConnectionPool.getInstance();

	private static final String SELECT_TOP_NEWS_SQL = "SELECT * FROM news WHERE news_status_id = 1 ORDER BY publish_date DESC LIMIT ?";
	private static final String SELECT_ALL_NEWS_SQL = "SELECT * FROM news WHERE news_status_id = 1 ORDER BY publish_date DESC";
	private static final String SELECT_BY_ID_SQL = "SELECT * FROM news WHERE id=?";
	private static final String INSERT_NEWS_SQL = "INSERT INTO news(title, brief, content_path, publish_date, news_status_id, authors_text) VALUES (?, ?, ?, ?, ?, ?)";
	private static final String UPDATE_NEWS_SQL = "UPDATE news SET title=?, brief=?, content_path=?, publish_date=?, news_status_id=?, authors_text=? WHERE id=?";
	private static final String DELETE_NEWS_SQL = "DELETE FROM news WHERE id=?";
	private static final String COUNT_ALL_SQL = "SELECT COUNT(*) FROM news WHERE news_status_id = 1";
	private static final String FIND_PAGE_SQL = "SELECT * FROM news WHERE news_status_id = 1 ORDER BY publish_date DESC LIMIT ? OFFSET ?";
	private static final String FIND_BY_AUTHOR_SQL = "SELECT n.* FROM news n " + "JOIN authors a ON n.id = a.news_id "
			+ "WHERE a.users_id = ? " + "ORDER BY n.publish_date DESC";

	@Override
	public List<News> takeTopNews(int count) throws DaoException {
		List<News> newsList = new ArrayList<>();
		try (Connection con = pool.takeConnection();
				PreparedStatement preparedStatement = con.prepareStatement(SELECT_TOP_NEWS_SQL)) {

			preparedStatement.setInt(1, count);
			try (ResultSet rs = preparedStatement.executeQuery()) {
				while (rs.next()) {
					newsList.add(mapRowToNews(rs));
				}
			}
			return newsList;

		} catch (SQLException e) {
			throw new DaoException("Ошибка при получении последних новостей", e);
		}
	}

	@Override
	public List<News> findAllNews() throws DaoException {
		List<News> newsList = new ArrayList<>();
		try (Connection con = pool.takeConnection();
				PreparedStatement preparedStatement = con.prepareStatement(SELECT_ALL_NEWS_SQL);
				ResultSet rs = preparedStatement.executeQuery()) {

			while (rs.next()) {
				newsList.add(mapRowToNews(rs));
			}
			return newsList;

		} catch (SQLException e) {
			throw new DaoException("Ошибка при получении всех новостей", e);
		}
	}

	@Override
	public Optional<News> findById(int id) throws DaoException {
		try (Connection con = pool.takeConnection();
				PreparedStatement preparedStatement = con.prepareStatement(SELECT_BY_ID_SQL)) {

			preparedStatement.setInt(1, id);
			try (ResultSet rs = preparedStatement.executeQuery()) {
				if (!rs.next()) {
					return Optional.empty();
				}

				News news = mapRowToNews(rs);
				readContentFromFile(news.getContentPath()).ifPresent(news::setContent);
				return Optional.of(news);
			}

		} catch (SQLException e) {
			throw new DaoException("Ошибка при получении новости по ID", e);
		}
	}

	@Override
	public void addNews(News news) throws DaoException {
		executeInTransaction(connection -> {
			try (PreparedStatement preparedStatement = connection.prepareStatement(INSERT_NEWS_SQL,
					Statement.RETURN_GENERATED_KEYS)) {

				preparedStatement.setString(1, news.getTitle());
				preparedStatement.setString(2, news.getBrief());
				preparedStatement.setString(3, news.getContentPath());
				preparedStatement.setString(4, news.getPublishDate());
				preparedStatement.setInt(5, news.getStatusId());
				preparedStatement.setString(6, news.getAuthorsText());

				int affectedRows = preparedStatement.executeUpdate();
				if (affectedRows == 0) {
					throw new DaoException("Не удалось добавить новость");
				}

				try (ResultSet rs = preparedStatement.getGeneratedKeys()) {
					if (rs.next()) {
						news.setId(rs.getInt(1));
					}
				}
			}
		}, "Ошибка при добавлении новости");
	}

	@Override
	public void updateNews(News news) throws DaoException {
		executeInTransaction(connection -> {
			try (PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_NEWS_SQL)) {

				preparedStatement.setString(1, news.getTitle());
				preparedStatement.setString(2, news.getBrief());
				preparedStatement.setString(3, news.getContentPath());
				preparedStatement.setString(4, news.getPublishDate());
				preparedStatement.setInt(5, news.getStatusId());
				preparedStatement.setString(6, news.getAuthorsText());
				preparedStatement.setInt(7, news.getId());

				int affectedRows = preparedStatement.executeUpdate();
				if (affectedRows == 0) {
					throw new DaoException("Не удалось обновить новость");
				}
			}
		}, "Ошибка при обновлении новости");
	}

	@Override
	public void deleteNews(int id) throws DaoException {
		executeInTransaction(connection -> {
			try (PreparedStatement preparedStatement = connection.prepareStatement(DELETE_NEWS_SQL)) {

				preparedStatement.setInt(1, id);

				int affectedRows = preparedStatement.executeUpdate();
				if (affectedRows == 0) {
					throw new DaoException("Не удалось удалить новость");
				}
			}
		}, "Ошибка при удалении новости");
	}

	@Override
	public long countAllNews() throws DaoException {
		try (Connection con = pool.takeConnection();
				PreparedStatement preparedStatement = con.prepareStatement(COUNT_ALL_SQL);
				ResultSet rs = preparedStatement.executeQuery()) {

			return rs.next() ? rs.getLong(1) : 0;

		} catch (SQLException e) {
			throw new DaoException("Ошибка при подсчете количества новостей", e);
		}
	}

	@Override
	public List<News> findPage(int offset, int limit) throws DaoException {
		List<News> newsList = new ArrayList<>();
		try (Connection con = pool.takeConnection();
				PreparedStatement preparedStatement = con.prepareStatement(FIND_PAGE_SQL)) {

			preparedStatement.setInt(1, limit);
			preparedStatement.setInt(2, offset);

			try (ResultSet rs = preparedStatement.executeQuery()) {
				while (rs.next()) {
					newsList.add(mapRowToNews(rs));
				}
			}
			return newsList;

		} catch (SQLException e) {
			throw new DaoException("Ошибка при получении страницы новостей", e);
		}
	}

	@Override
	public List<News> findAllNewsForAdmin() throws DaoException {
		List<News> newsList = new ArrayList<>();
		String sql = "SELECT * FROM news ORDER BY publish_date DESC";
		try (Connection con = pool.takeConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				newsList.add(mapRowToNews(rs));
			}
			return newsList;
		} catch (SQLException e) {
			throw new DaoException("Ошибка при получении всех новостей (для админа)", e);
		}
	}

	@Override
	public List<News> topNews(int count) throws DaoException {
		return takeTopNews(count);
	}

	@Override
	public Optional<News> findByIdWithoutContent(int id) throws DaoException {
		try (Connection con = pool.takeConnection();
				PreparedStatement preparedStatement = con.prepareStatement(SELECT_BY_ID_SQL)) {
			preparedStatement.setInt(1, id);
			try (ResultSet rs = preparedStatement.executeQuery()) {
				if (!rs.next())
					return Optional.empty();
				return Optional.of(mapRowToNews(rs));
			}
		} catch (SQLException e) {
			throw new DaoException("Ошибка при получении новости по ID", e);
		}
	}

	@Override
	public List<News> findNewsByAuthorId(int userId) throws DaoException {
		List<News> newsList = new ArrayList<>();
		try (Connection con = pool.takeConnection(); PreparedStatement ps = con.prepareStatement(FIND_BY_AUTHOR_SQL)) {
			ps.setInt(1, userId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					newsList.add(mapRowToNews(rs));
				}
			}
			return newsList;
		} catch (SQLException e) {
			throw new DaoException("Ошибка при получении новостей автора с id: " + userId, e);
		}
	}

	private void executeInTransaction(TransactionOperation operation, String errorMessage) throws DaoException {
		Connection connection = null;
		try {
			connection = pool.takeConnection();
			connection.setAutoCommit(false);
			operation.execute(connection);
			connection.commit();

		} catch (SQLException e) {
			rollbackQuietly(connection);
			throw new DaoException(errorMessage, e);
		} catch (DaoException e) {
			rollbackQuietly(connection);
			throw e;
		} finally {
			closeConnectionQuietly(connection);
		}
	}

	@FunctionalInterface
	private interface TransactionOperation {
		void execute(Connection connection) throws SQLException, DaoException;
	}

	private News mapRowToNews(ResultSet rs) throws SQLException {
		News news = new News();
		news.setId(rs.getInt("id"));
		news.setTitle(rs.getString("title"));
		news.setBrief(rs.getString("brief"));
		news.setContentPath(rs.getString("content_path"));
		news.setPublishDate(rs.getString("publish_date"));
		news.setStatusId(rs.getInt("news_status_id"));
		news.setAuthorsText(rs.getString("authors_text"));
		return news;
	}

	private Optional<String> readContentFromFile(String filePath) {
		try (InputStream is = getClass().getClassLoader().getResourceAsStream("news_files/" + filePath)) {
			if (is == null) {
				throw new DaoRuntimeException("Файл не найден: " + filePath);
			}
			String content = new String(is.readAllBytes(), StandardCharsets.UTF_8);
			return Optional.of(content);
		} catch (IOException e) {
			throw new DaoRuntimeException("Ошибка при чтении файла: " + filePath, e);
		}
	}

	private void rollbackQuietly(Connection connection) {
		if (connection != null) {
			try {
				connection.rollback();
			} catch (SQLException ex) {
				System.err.println("Ошибка при откате транзакции: " + ex.getMessage());
			}
		}
	}

	private void closeConnectionQuietly(Connection connection) {
		if (connection != null) {
			try {
				connection.setAutoCommit(true);
				connection.close();
			} catch (SQLException e) {
				throw new DaoRuntimeException("Ошибка при закрытии соединения", e);
			}
		}
	}
}
