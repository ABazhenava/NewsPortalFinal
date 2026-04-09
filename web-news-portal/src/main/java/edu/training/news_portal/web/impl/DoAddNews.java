package edu.training.news_portal.web.impl;

import java.io.IOException;
import java.time.LocalDate;

import edu.training.news_portal.beans.*;
import edu.training.news_portal.service.*;
import edu.training.news_portal.util.NewsValidator;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DoAddNews implements Command {

	private final NewsService newsService = ServiceProvider.getInstance().getNewsService();
	private final UserSecurity userService = ServiceProvider.getInstance().getUserSecurity();
	private final AuthorsService authorsService = ServiceProvider.getInstance().getAuthorsService();

	private static final int STATUS_PUBLISHED = 1;
	private static final int STATUS_DRAFT = 2;

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null) {
			response.sendRedirect("NewsPortalController?command=page_auth&message=need_auth");
			return;
		}

		User user = (User) session.getAttribute("auth");
		if (user == null) {
			response.sendRedirect("NewsPortalController?command=page_auth&message=need_auth");
			return;
		}

		int userId = user.getId();
		String action = request.getParameter("action");

		int statusId = "publish".equalsIgnoreCase(action) ? STATUS_PUBLISHED : STATUS_DRAFT;

		News news = new NewsBuilder().setTitle(request.getParameter("title")).setBrief(request.getParameter("brief"))
				.setContentPath(request.getParameter("contentPath")).setPublishDate(LocalDate.now().toString())
				.setStatusId(statusId).build();

		String authors = request.getParameter("author");
		if (authors != null && !authors.isBlank()) {
			news.setAuthorsText(authors);
		} else {
			news.setAuthorsText("");
		}

		try {
			if (!NewsValidator.getInstance().isValid(news)) {
				response.sendRedirect("NewsPortalController?command=page_add_news&error=true");
				return;
			}

			newsService.addNews(news);

			if (user.getRoleId() == 3) { // 3 - обычный пользователь
				userService.promoteFromUserToReporter(userId);
			}

			authorsService.addAuthorToNews(userId, news.getId());

			response.sendRedirect("NewsPortalController?command=page_news_list&added=true");

		} catch (ServiceException e) {
			e.printStackTrace();
			response.sendRedirect("NewsPortalController?command=page_add_news&error=true");
		}
	}
}
