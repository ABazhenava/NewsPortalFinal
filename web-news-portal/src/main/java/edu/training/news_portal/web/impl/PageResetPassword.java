package edu.training.news_portal.web.impl;

import java.io.IOException;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class PageResetPassword implements Command {
    
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String token = request.getParameter("token");
        
        if (token == null || token.isBlank()) {
            response.sendRedirect("NewsPortalController?command=page_forgot_password&error=invalid_token");
            return;
        }
        
        request.setAttribute("token", token);
        request.getRequestDispatcher("WEB-INF/jsp/resetPassword.jsp").forward(request, response);
    }
}
