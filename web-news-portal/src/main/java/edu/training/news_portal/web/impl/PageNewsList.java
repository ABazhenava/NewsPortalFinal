package edu.training.news_portal.web.impl;

import java.io.IOException;
import edu.training.news_portal.beans.News;
import edu.training.news_portal.beans.Page;
import edu.training.news_portal.service.NewsService;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class PageNewsList implements Command {

    private final NewsService newsService = ServiceProvider.getInstance().getNewsService();
    
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String pageParam = request.getParameter("page");
            String sizeParam = request.getParameter("pageSize");
            
            int pageNumber = 1;
            int pageSize = 3;
            
            if (pageParam != null && !pageParam.isEmpty()) {
                try {
                    pageNumber = Integer.parseInt(pageParam);
                } catch (NumberFormatException e) {
                    pageNumber = 1;
                }
            }
            
            if (sizeParam != null && !sizeParam.isEmpty()) {
                try {
                    pageSize = Integer.parseInt(sizeParam);
                } catch (NumberFormatException e) {
                    pageSize = 3;
                }
            }
            
            Page<News> page = newsService.findNewsPage(pageNumber, pageSize);
          
            request.setAttribute("newsList", page.getContent());
            request.setAttribute("currentPage", page.getPage());
            request.setAttribute("totalPages", page.getTotalPages());
            request.setAttribute("totalItems", page.getTotalItems());
            request.setAttribute("pageSize", pageSize);
            
            System.out.println("=== PageNewsList ===");
            System.out.println("Запрошена страница: " + pageNumber);
            System.out.println("Текущая страница: " + page.getPage());
            System.out.println("Всего страниц: " + page.getTotalPages());
            System.out.println("Всего новостей: " + page.getTotalItems());
            System.out.println("Новостей на странице: " + page.getContent().size());
            
            request.getRequestDispatcher("WEB-INF/jsp/newsList.jsp").forward(request, response);

        } catch (ServiceException e) {
            e.printStackTrace();
            response.sendRedirect("NewsPortalController?command=page_main&error=true");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("NewsPortalController?command=page_main&error=true");
        }
    }
}
