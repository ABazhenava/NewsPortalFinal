package edu.training.news_portal.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@WebServlet("/NewsPortalController")
public class NewsPortalController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private static final Logger logger = LoggerFactory.getLogger(NewsPortalController.class);
    
    private final CommandProvider provider = new CommandProvider();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        process(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        process(request, response);
    }

    private void process(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String commandParam = request.getParameter("command");
        
        if (commandParam == null || commandParam.isBlank()) {
            commandParam = RequestPath.NO_COMMAND.name();
        }
        
        logger.info("Выполнение команды: {}", commandParam);
        
        try {
            provider.take(commandParam).execute(request, response);
        } catch (Exception e) {
            logger.error("Ошибка при выполнении команды: {}", commandParam, e);
            response.sendRedirect("error.jsp");
        }
    }
}
