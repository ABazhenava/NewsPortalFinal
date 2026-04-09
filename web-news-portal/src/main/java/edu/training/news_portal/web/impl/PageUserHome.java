package edu.training.news_portal.web.impl;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import edu.training.news_portal.beans.News;
import edu.training.news_portal.beans.User;
import edu.training.news_portal.service.AuthorsService;
import edu.training.news_portal.service.NewsService;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class PageUserHome implements Command {

	private final NewsService newsService = ServiceProvider.getInstance().getNewsService();
	private final AuthorsService authorsService = ServiceProvider.getInstance().getAuthorsService();

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			User user = (User) request.getSession().getAttribute("auth");
			if (user == null) {
				response.sendRedirect("NewsPortalController?command=page_auth&message=need_auth");
				return;
			}

			int userId = user.getId();
			int roleId = user.getRoleId();

			List<News> news;

			if (roleId == 1 || roleId == 5) {
				news = newsService.findAllNewsForAdmin();
			} else if (roleId == 2 || roleId == 4) {
				news = newsService.findNewsByAuthorId(userId);
			} else {
				news = newsService.takeTopNews(3);
			}

			Map<Integer, Boolean> canEditMap = new HashMap<>();
			for (News n : news) {
				boolean canEdit = false;

				if (roleId == 1 || roleId == 5) {
					canEdit = true;
				} else {
					Optional<Integer> authorId = authorsService.findUserIdByNewsId(n.getId());
					if (authorId.isPresent() && authorId.get() == userId) {
						canEdit = true;
					}
				}
				canEditMap.put(n.getId(), canEdit);
			}

			request.setAttribute("topNews", news);
			request.setAttribute("canEditMap", canEditMap);
			request.getRequestDispatcher("WEB-INF/jsp/userHome.jsp").forward(request, response);

		} catch (ServiceException e) {
			e.printStackTrace();
			response.sendRedirect("NewsPortalController?command=no_command");
		}
	}
}
