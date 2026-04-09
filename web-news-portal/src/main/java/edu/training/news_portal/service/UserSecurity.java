package edu.training.news_portal.service;

import java.util.Optional;
import edu.training.news_portal.beans.RegistrationInfo;
import edu.training.news_portal.beans.User;

public interface UserSecurity {

	Optional<User> signIn(String login, String password) throws ServiceException;

	boolean signUp(RegistrationInfo regInfo) throws ServiceException;

	Optional<User> findByEmail(String email) throws ServiceException;

	void promoteFromUserToReporter(int userId) throws ServiceException;

	boolean isRoleAdmin(int userId) throws ServiceException;

	boolean isRoleReporter(int userId, int newsId) throws ServiceException;

	Optional<User> findById(int userId) throws ServiceException;

	void sendPasswordResetLink(String email) throws ServiceException;

	void resetPassword(String token, String newPassword) throws ServiceException;

	void updateProfile(int userId, String name, String surname, String email) throws ServiceException;

	boolean checkPassword(int userId, String password) throws ServiceException;
	
	void updatePassword(int userId, String newPassword) throws ServiceException;

}
