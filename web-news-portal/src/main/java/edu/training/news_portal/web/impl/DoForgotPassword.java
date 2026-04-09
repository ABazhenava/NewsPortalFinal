package edu.training.news_portal.web.impl;

import java.io.IOException;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.service.UserSecurity;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DoForgotPassword implements Command {
    
    private final UserSecurity userSecurity = ServiceProvider.getInstance().getUserSecurity();
    
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("=== DoForgotPassword.execute() ===");
        
        String email = request.getParameter("email");
        System.out.println("Email: " + email);
        
        if (email == null || email.isBlank()) {
            System.out.println("Ошибка: email пустой");
            response.sendRedirect("NewsPortalController?command=page_forgot_password&error=empty_email");
            return;
        }
        
        try {
            System.out.println("Вызов userSecurity.sendPasswordResetLink()...");
            userSecurity.sendPasswordResetLink(email);
            System.out.println("Метод выполнен успешно");
            response.sendRedirect("NewsPortalController?command=page_forgot_password&success=true");
            
        } catch (ServiceException e) {
            System.err.println("=== ServiceException ===");
            System.err.println("Сообщение: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("NewsPortalController?command=page_forgot_password&error=system");
        } catch (Exception e) {
            System.err.println("=== Неожиданное исключение ===");
            System.err.println("Тип: " + e.getClass().getName());
            System.err.println("Сообщение: " + e.getMessage());
            e.printStackTrace();
            response.sendRedirect("NewsPortalController?command=page_forgot_password&error=system");
        }
    }
}
