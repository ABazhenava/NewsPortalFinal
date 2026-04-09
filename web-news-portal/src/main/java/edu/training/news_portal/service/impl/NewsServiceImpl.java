package edu.training.news_portal.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import edu.training.news_portal.beans.News;
import edu.training.news_portal.beans.Page;
import edu.training.news_portal.dao.DaoException;
import edu.training.news_portal.dao.DaoProvider;
import edu.training.news_portal.dao.NewsDao;
import edu.training.news_portal.service.NewsService;
import edu.training.news_portal.service.ServiceException;

public class NewsServiceImpl implements NewsService {

	private final NewsDao newsDao = DaoProvider.getInstance().getNewsDao();

	private static final int DEFAULT_PAGE_SIZE = 9;
	private static final int MAX_PAGE_SIZE = 50;
	private static final int MAX_TOP_NEWS_COUNT = 10;

	@Override
	public List<News> takeTopNews(int count) throws ServiceException {
		if (count <= 0 || count > MAX_TOP_NEWS_COUNT) {
			throw new ServiceException("Некорректное количество топ-новостей: " + count);
		}
		try {
			return newsDao.takeTopNews(count);
		} catch (DaoException e) {
			throw new ServiceException("Не удалось получить топ-новости", e);
		}
	}

	@Override
	public List<News> findAllNews() throws ServiceException {
		try {
			return newsDao.findAllNews();
		} catch (DaoException e) {
			throw new ServiceException("Не удалось получить список новостей", e);
		}
	}

	@Override
	public Optional<News> findById(int id) throws ServiceException {
		if (id <= 0) {
			throw new ServiceException("ID новости должен быть положительным числом");
		}
		try {
			return newsDao.findById(id);
		} catch (DaoException e) {
			throw new ServiceException("Не удалось найти новость с ID: " + id, e);
		}
	}

	@Override
	public void addNews(News news) throws ServiceException {
		if (news == null) {
			throw new ServiceException("Новость не может быть пустой");
		}
		try {
			newsDao.addNews(news);
		} catch (DaoException e) {
			throw new ServiceException("Не удалось добавить новость", e);
		}
	}

	@Override
	public void updateNews(News news) throws ServiceException {
		if (news == null) {
			throw new ServiceException("Новость не может быть пустой");
		}
		if (news.getId() <= 0) {
			throw new ServiceException("ID новости должен быть положительным числом");
		}
		try {
			newsDao.updateNews(news);
		} catch (DaoException e) {
			throw new ServiceException("Не удалось обновить новость с ID: " + news.getId(), e);
		}
	}

	@Override
	public void deleteNews(int id) throws ServiceException {
		if (id <= 0) {
			throw new ServiceException("ID новости должен быть положительным числом");
		}
		try {
			newsDao.deleteNews(id);
		} catch (DaoException e) {
			throw new ServiceException("Не удалось удалить новость с ID: " + id, e);
		}
	}

	@Override
	public Page<News> findNewsPage(int page, int size) throws ServiceException {
		int safeSize = size <= 0 ? 3 : Math.min(size, 20);
		int safePage = Math.max(1, page);

		System.out.println("=== findNewsPage ===");
		System.out.println("Запрошена страница: " + page);
		System.out.println("Размер страницы: " + safeSize);
		System.out.println("Безопасная страница: " + safePage);

		try {
			long totalItems = newsDao.countAllNews();
			System.out.println("Всего новостей: " + totalItems);

			if (totalItems == 0) {
				return new Page<>(new ArrayList<>(), 1, safeSize, 0);
			}

			int totalPages = (int) Math.max(1, (totalItems + safeSize - 1) / safeSize);
			System.out.println("Всего страниц: " + totalPages);

			if (safePage > totalPages) {
				safePage = totalPages;
				System.out.println("Скорректированная страница: " + safePage);
			}

			int offset = (safePage - 1) * safeSize;
			System.out.println("Смещение (offset): " + offset);

			List<News> content = newsDao.findPage(offset, safeSize);
			System.out.println("Получено новостей: " + content.size());

			return new Page<>(content, safePage, safeSize, totalItems);

		} catch (DaoException e) {
			throw new ServiceException("Не удалось получить страницу с новостями", e);
		}
	}

	@Override
	public Optional<News> findByIdWithoutContent(int id) throws ServiceException {
		if (id <= 0) {
			throw new ServiceException("ID новости должен быть положительным числом");
		}
		try {
			return newsDao.findByIdWithoutContent(id);
		} catch (DaoException e) {
			throw new ServiceException("Не удалось найти новость с ID: " + id, e);
		}
	}

	@Override
	public List<News> findAllNewsForAdmin() throws ServiceException {
		try {
			return newsDao.findAllNewsForAdmin();
		} catch (DaoException e) {
			throw new ServiceException("Не удалось получить список всех новостей (для админа)", e);
		}
	}

	@Override
	public List<News> findNewsByAuthorId(int userId) throws ServiceException {
		try {
			return newsDao.findNewsByAuthorId(userId);
		} catch (DaoException e) {
			throw new ServiceException("Ошибка получения новостей автора", e);
		}
	}
}
