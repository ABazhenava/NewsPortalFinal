package edu.training.news_portal.web.impl;

import java.io.IOException;
import java.util.Optional;

import edu.training.news_portal.beans.News;
import edu.training.news_portal.service.NewsService;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class PageEditNews implements Command {

	private final NewsService newsService = ServiceProvider.getInstance().getNewsService();

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String idParam = request.getParameter("id");
		if (idParam == null || idParam.isBlank()) {
			response.sendRedirect("NewsPortalController?command=page_news_list&error=true");
			return;
		}

		try {
			int newsId = Integer.parseInt(idParam);

			Optional<News> newsOpt = newsService.findByIdWithoutContent(newsId);

			if (newsOpt.isEmpty()) {
				response.sendRedirect("NewsPortalController?command=page_news_list&error=notfound");
				return;
			}

			News news = newsOpt.get();

			if (request.getAttribute("editError") != null) {
				request.setAttribute("editError", request.getAttribute("editError"));
				request.setAttribute("errorMessage", request.getAttribute("errorMessage"));

				if (request.getAttribute("news") != null) {
					news = (News) request.getAttribute("news");
				}
			}

			if (request.getParameter("error") != null && request.getAttribute("editError") == null) {
				request.setAttribute("editError", true);
				request.setAttribute("errorMessage", "Произошла ошибка. Проверьте корректность введённых данных.");
			}

			request.setAttribute("news", news);
			request.getRequestDispatcher("WEB-INF/jsp/editNews.jsp").forward(request, response);

		} catch (NumberFormatException | ServiceException e) {
			e.printStackTrace();
			response.sendRedirect("NewsPortalController?command=page_news_list&error=true");
		}
	}
}
