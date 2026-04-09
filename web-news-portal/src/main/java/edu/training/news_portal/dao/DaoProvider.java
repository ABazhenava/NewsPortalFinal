package edu.training.news_portal.dao;

import edu.training.news_portal.dao.impl.DBAuthorsDao;
import edu.training.news_portal.dao.impl.DBNewsDao;
import edu.training.news_portal.dao.impl.DBPasswordResetDao;
import edu.training.news_portal.dao.impl.DBUserDao;

public final class DaoProvider {

	private static final DaoProvider instance = new DaoProvider();
	private final NewsDao newsDao = new DBNewsDao();
	private final UserDao userDao = new DBUserDao();
	private final AuthorsDao authorsDao = new DBAuthorsDao();
	private final PasswordResetDao passwordResetDao = new DBPasswordResetDao();

	private DaoProvider() {
	}

	public NewsDao getNewsDao() {
		return newsDao;
	}

	public UserDao getUserDao() {
		return userDao;
	}

	public AuthorsDao getAuthorsDao() {
		return authorsDao;
	}

	public PasswordResetDao getPasswordResetDao() {
		return passwordResetDao;
	}

	public static DaoProvider getInstance() {
		return instance;
	}
}
