package edu.training.news_portal.web.impl;

import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import edu.training.news_portal.beans.News;
import edu.training.news_portal.beans.Page;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.service.NewsService;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class PageMain implements Command {

	private static final Logger logger = LoggerFactory.getLogger(PageMain.class);

	private static final int DEFAULT_PAGE_NUMBER = 1;
	private static final int DEFAULT_PAGE_SIZE = 3;
	private static final int MAX_PAGE_SIZE = 20;
	private static final String PARAM_PAGE = "page";
	private static final String PARAM_PAGE_SIZE = "pageSize";
	private static final String ATTR_TOP_NEWS = "topNews";
	private static final String ATTR_CURRENT_PAGE = "currentPage";
	private static final String ATTR_TOTAL_PAGES = "totalPages";
	private static final String ATTR_TOTAL_ITEMS = "totalItems";
	private static final String JSP_PATH = "WEB-INF/jsp/main.jsp";
	private static final String ERROR_REDIRECT = "NewsPortalController?command=no_command";

	private final NewsService newsService = ServiceProvider.getInstance().getNewsService();

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		int pageNumber = parsePageNumber(request.getParameter(PARAM_PAGE));
		int pageSize = parsePageSize(request.getParameter(PARAM_PAGE_SIZE));

		try {
			Page<News> newsPage = newsService.findNewsPage(pageNumber, pageSize);

			request.setAttribute(ATTR_TOP_NEWS, newsPage.getContent());
			request.setAttribute(ATTR_CURRENT_PAGE, newsPage.getPage());
			request.setAttribute(ATTR_TOTAL_PAGES, newsPage.getTotalPages());
			request.setAttribute(ATTR_TOTAL_ITEMS, newsPage.getTotalItems());

			System.out.println("=== PageMain ===");
			System.out.println("Текущая страница: " + newsPage.getPage());
			System.out.println("Всего страниц: " + newsPage.getTotalPages());
			System.out.println("Всего новостей: " + newsPage.getTotalItems());
			System.out.println("Новостей на странице: " + newsPage.getContent().size());

			request.getRequestDispatcher(JSP_PATH).forward(request, response);

		} catch (ServiceException e) {
			logger.error("Ошибка загрузки главной страницы. Параметры: page={}, pageSize={}", pageNumber, pageSize, e);
			response.sendRedirect(ERROR_REDIRECT);
		}
	}

	private int parsePageNumber(String pageParam) {
		if (pageParam == null) {
			return DEFAULT_PAGE_NUMBER;
		}
		try {
			int page = Integer.parseInt(pageParam);
			return Math.max(page, DEFAULT_PAGE_NUMBER);
		} catch (NumberFormatException e) {
			logger.warn("Неверный формат номера страницы: {}", pageParam);
			return DEFAULT_PAGE_NUMBER;
		}
	}

	private int parsePageSize(String sizeParam) {
		if (sizeParam == null) {
			return DEFAULT_PAGE_SIZE;
		}
		try {
			int size = Integer.parseInt(sizeParam);
			if (size < 1)
				return DEFAULT_PAGE_SIZE;
			if (size > MAX_PAGE_SIZE)
				return MAX_PAGE_SIZE;
			return size;
		} catch (NumberFormatException e) {
			logger.warn("Неверный формат размера страницы: {}", sizeParam);
			return DEFAULT_PAGE_SIZE;
		}
	}
}
