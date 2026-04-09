package edu.training.news_portal.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import edu.training.news_portal.dao.AuthorsDao;
import edu.training.news_portal.dao.DaoException;
import edu.training.news_portal.dao.pool.ConnectionPool;

public class DBAuthorsDao implements AuthorsDao {

	private final ConnectionPool pool = ConnectionPool.getInstance();

	private static final String INSERT_AUTHORS_SQL = "INSERT INTO authors (users_id, news_id) VALUES (?, ?)";
	private static final String DELETE_AUTHORS_SQL = "DELETE FROM authors WHERE news_id = ?";
	private static final String FIND_USER_BY_NEWS_ID = "SELECT users_id FROM authors WHERE news_id = ?";

	@Override
	public void addAuthorToNews(int userId, int newsId) throws DaoException {
		System.out.println("=== addAuthorToNews ===");
		System.out.println("userId: " + userId);
		System.out.println("newsId: " + newsId);

		try (Connection con = pool.takeConnection();
				PreparedStatement preparedStatement = con.prepareStatement(INSERT_AUTHORS_SQL)) {

			preparedStatement.setInt(1, userId);
			preparedStatement.setInt(2, newsId);
			preparedStatement.executeUpdate();
			System.out.println("Автор успешно добавлен");

		} catch (SQLException e) {
			System.err.println("SQL ошибка: " + e.getMessage());
			throw new DaoException("Ошибка при добавлении автора к новости. userId: " + userId + ", newsId: " + newsId,
					e);
		}
	}

	@Override
	public void deleteAuthorFromNews(int newsId) throws DaoException {
		System.out.println("=== deleteAuthorFromNews ===");
		System.out.println("newsId: " + newsId);

		try (Connection con = pool.takeConnection();
				PreparedStatement preparedStatement = con.prepareStatement(DELETE_AUTHORS_SQL)) {

			preparedStatement.setInt(1, newsId);
			preparedStatement.executeUpdate();
			System.out.println("Автор удален");

		} catch (SQLException e) {
			throw new DaoException("Ошибка при удалении авторов новости. newsId: " + newsId, e);
		}
	}

	@Override
	public Optional<Integer> findUserIdByNewsId(int newsId) throws DaoException {
		try (Connection con = pool.takeConnection();
				PreparedStatement preparedStatement = con.prepareStatement(FIND_USER_BY_NEWS_ID)) {
			preparedStatement.setInt(1, newsId);
			ResultSet rs = preparedStatement.executeQuery();
			if (rs.next()) {
				return Optional.of(rs.getInt("users_id"));
			} else {
				return Optional.empty();
			}
		} catch (SQLException e) {
			throw new DaoException("Ошибка при поиске автора новости. newsId: " + newsId, e);
		}
	}
}
