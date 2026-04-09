package edu.training.news_portal.web.impl;

import java.io.IOException;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.service.UserSecurity;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DoResetPassword implements Command {
    
    private final UserSecurity userSecurity = ServiceProvider.getInstance().getUserSecurity();
    
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String token = request.getParameter("token");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirm_password");
        
        if (token == null || token.isBlank()) {
            response.sendRedirect("NewsPortalController?command=page_forgot_password&error=invalid_token");
            return;
        }
        
        if (password == null || password.isBlank()) {
            response.sendRedirect("NewsPortalController?command=page_reset_password&token=" + token + "&error=empty_password");
            return;
        }
        
        if (password.length() < 6) {
            response.sendRedirect("NewsPortalController?command=page_reset_password&token=" + token + "&error=short_password");
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            response.sendRedirect("NewsPortalController?command=page_reset_password&token=" + token + "&error=password_mismatch");
            return;
        }
        
        try {
            userSecurity.resetPassword(token, password);
            response.sendRedirect("NewsPortalController?command=page_auth&reset_success=true");
            
        } catch (ServiceException e) {
            e.printStackTrace();
            response.sendRedirect("NewsPortalController?command=page_reset_password&token=" + token + "&error=system");
        }
    }
}
