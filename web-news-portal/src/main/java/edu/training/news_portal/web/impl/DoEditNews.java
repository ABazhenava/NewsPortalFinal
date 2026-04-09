package edu.training.news_portal.web.impl;

import java.io.IOException;
import java.util.Optional;

import edu.training.news_portal.beans.News;
import edu.training.news_portal.beans.NewsBuilder;
import edu.training.news_portal.beans.User;
import edu.training.news_portal.service.AuthorsService;
import edu.training.news_portal.service.NewsService;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.service.UserSecurity;
import edu.training.news_portal.util.NewsValidator;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DoEditNews implements Command {

    private final NewsService newsService = ServiceProvider.getInstance().getNewsService();
    private final UserSecurity userService = ServiceProvider.getInstance().getUserSecurity();
    private final AuthorsService authorsService = ServiceProvider.getInstance().getAuthorsService();

    private static final int STATUS_PUBLISHED = 1;
    private static final int STATUS_DRAFT = 2;

    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        if (idParam == null || idParam.isBlank()) {
            response.sendRedirect("NewsPortalController?command=page_news_list&error=true");
            return;
        }

        try {
            int newsId = Integer.parseInt(idParam);

            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("auth") == null) {
                response.sendRedirect("NewsPortalController?command=page_auth&message=need_auth");
                return;
            }

            User user = (User) session.getAttribute("auth");
            int userId = user.getId();
            int roleId = user.getRoleId();

            boolean isAdmin = (roleId == 1 || roleId == 5);
            boolean isAuthor = authorsService.findUserIdByNewsId(newsId).orElse(0) == userId;

            if (!isAdmin && !isAuthor) {
                response.sendRedirect("NewsPortalController?command=page_news_list&error=unauthorized");
                return;
            }

            Optional<News> existingNewsOpt = newsService.findByIdWithoutContent(newsId);
            if (existingNewsOpt.isEmpty()) {
                response.sendRedirect("NewsPortalController?command=page_news_list&error=notfound");
                return;
            }
            News existingNews = existingNewsOpt.get();
            String oldPublishDate = existingNews.getPublishDate();

            String action = request.getParameter("action");
            int statusId = "publish".equalsIgnoreCase(action) ? STATUS_PUBLISHED : STATUS_DRAFT;

            String title = request.getParameter("title");
            String brief = request.getParameter("brief");
            String contentPath = request.getParameter("contentPath");
            String authors = request.getParameter("author");

            NewsBuilder builder = new NewsBuilder()
                    .setTitle(title)
                    .setBrief(brief)
                    .setContentPath(contentPath)
                    .setPublishDate(oldPublishDate)
                    .setStatusId(statusId);

            News news = builder.build();
            news.setId(newsId);
            news.setAuthorsText(authors != null ? authors : "");

            NewsValidator validator = NewsValidator.getInstance();
            boolean isTitleValid = validator.isValidTitle(news.getTitle());
            boolean isBriefValid = validator.isValidBrief(news.getBrief());
            boolean isContentPathValid = validator.isValidContentPath(news.getContentPath());
            boolean isStatusValid = validator.isValidStatusId(news.getStatusId());

            if (!isTitleValid || !isBriefValid || !isContentPathValid || !isStatusValid) {
                String errorField = "";
                if (!isTitleValid) errorField = "Заголовок";
                else if (!isBriefValid) errorField = "Краткое описание";
                else if (!isContentPathValid) errorField = "Ссылка на полный текст";
                else if (!isStatusValid) errorField = "Статус";
                
                request.setAttribute("editError", true);
                request.setAttribute("errorMessage", "Ошибка в поле: " + errorField + ". Проверьте корректность данных.");
                request.setAttribute("news", news);
                request.getRequestDispatcher("NewsPortalController?command=page_edit_news&id=" + newsId).forward(request, response);
                return;
            }

            newsService.updateNews(news);
            response.sendRedirect("NewsPortalController?command=page_news_list&updated=true");

        } catch (NumberFormatException | ServiceException e) {
            e.printStackTrace();
            try {
                request.setAttribute("editError", true);
                request.setAttribute("errorMessage", "Произошла техническая ошибка. Попробуйте позже.");
                request.getRequestDispatcher("NewsPortalController?command=page_edit_news&id=" + idParam).forward(request, response);
            } catch (Exception ex) {
                response.sendRedirect("NewsPortalController?command=page_edit_news&id=" + idParam + "&error=true");
            }
        }
    }
}
