package edu.training.news_portal.web.impl;

import java.io.IOException;
import edu.training.news_portal.beans.User;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.service.UserSecurity;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DoChangePassword implements Command {

    private final UserSecurity userSecurity = ServiceProvider.getInstance().getUserSecurity();

    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("auth") == null) {
            response.sendRedirect("NewsPortalController?command=page_auth&message=need_auth");
            return;
        }
        
        User currentUser = (User) session.getAttribute("auth");
        int userId = currentUser.getId();
        
        String oldPassword = request.getParameter("old_password");
        String newPassword = request.getParameter("new_password");
        String confirmPassword = request.getParameter("confirm_password");
        
        if (oldPassword == null || oldPassword.isBlank() ||
            newPassword == null || newPassword.isBlank() ||
            confirmPassword == null || confirmPassword.isBlank()) {
            response.sendRedirect("NewsPortalController?command=page_change_password&error=empty_fields");
            return;
        }
        
        if (newPassword.length() < 6) {
            response.sendRedirect("NewsPortalController?command=page_change_password&error=short_password");
            return;
        }
        
        if (!newPassword.equals(confirmPassword)) {
            response.sendRedirect("NewsPortalController?command=page_change_password&error=password_mismatch");
            return;
        }
        
        try {
                      if (!userSecurity.checkPassword(userId, oldPassword)) {
                response.sendRedirect("NewsPortalController?command=page_change_password&error=wrong_old_password");
                return;
            }
         
            userSecurity.updatePassword(userId, newPassword);
            
            response.sendRedirect("NewsPortalController?command=page_user_home&password_updated=true");
            
        } catch (ServiceException e) {
            e.printStackTrace();
            response.sendRedirect("NewsPortalController?command=page_change_password&error=system");
        }
    }
}
