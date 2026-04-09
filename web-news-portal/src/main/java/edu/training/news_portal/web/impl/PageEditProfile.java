package edu.training.news_portal.web.impl;

import java.io.IOException;
import edu.training.news_portal.beans.User;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class PageEditProfile implements Command {

    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("auth") == null) {
            response.sendRedirect("NewsPortalController?command=page_auth&message=need_auth");
            return;
        }
        
        User user = (User) session.getAttribute("auth");
        request.setAttribute("user", user);
        request.getRequestDispatcher("WEB-INF/jsp/editProfile.jsp").forward(request, response);
    }
}
