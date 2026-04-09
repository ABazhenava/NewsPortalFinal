package edu.training.news_portal.dao;

import java.util.Optional;
import edu.training.news_portal.beans.RegistrationInfo;
import edu.training.news_portal.beans.User;

public interface UserDao {

	Optional<User> checkControl(String email, String password) throws DaoException;

	boolean registration(RegistrationInfo regInfo) throws DaoException;

	Optional<User> findByEmail(String email) throws DaoException;

	Optional<User> findById(int userId) throws DaoException;

	void promoteFromUserToReporter(int userId) throws DaoException;

	boolean isRoleAdmin(int userId) throws DaoException;

	boolean isRoleReporter(int userId, int newsId) throws DaoException;

	void updatePassword(int userId, String newPassword) throws DaoException;
	
	boolean checkPassword(int userId, String password) throws DaoException;
	
	void updateProfile(int userId, String name, String surname, String email) throws DaoException;
		
}
