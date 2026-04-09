package edu.training.news_portal.web.impl;

import java.io.IOException;
import java.util.Optional;
import edu.training.news_portal.beans.User;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.service.UserSecurity;
import edu.training.news_portal.util.RegistrationValidator;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DoEditProfile implements Command {

    private final UserSecurity userSecurity = ServiceProvider.getInstance().getUserSecurity();
    private final RegistrationValidator validator = RegistrationValidator.getInstance();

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
        
        String name = request.getParameter("name");
        String surname = request.getParameter("surname");
        String email = request.getParameter("email");
        
        if (!validator.isValidName(name) || !validator.isValidSurname(surname) || !validator.isValidEmail(email)) {
            response.sendRedirect("NewsPortalController?command=page_edit_profile&error=invalid_data");
            return;
        }
        
        try {
            Optional<User> existingUser = userSecurity.findByEmail(email);
            if (existingUser.isPresent() && existingUser.get().getId() != userId) {
                response.sendRedirect("NewsPortalController?command=page_edit_profile&error=email_exists");
                return;
            }
            
            userSecurity.updateProfile(userId, name, surname, email);

            currentUser.setName(name);
            currentUser.setSurname(surname);
            currentUser.setEmail(email);
            session.setAttribute("auth", currentUser);
            
            response.sendRedirect("NewsPortalController?command=page_user_home&profile_updated=true");
            
        } catch (ServiceException e) {
            e.printStackTrace();
            response.sendRedirect("NewsPortalController?command=page_edit_profile&error=system");
        }
    }
}
