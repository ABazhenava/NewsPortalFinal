package edu.training.news_portal.dao;

import java.util.Optional;

public interface PasswordResetDao {

	void saveToken(int userId, String token, java.time.LocalDateTime expiryDate) throws DaoException;

	Optional<Integer> findUserIdByToken(String token) throws DaoException;

	void markTokenAsUsed(String token) throws DaoException;

	void deleteExpiredTokens() throws DaoException;

}
