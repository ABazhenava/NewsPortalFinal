package edu.training.news_portal.web.impl;

import java.io.IOException;
import java.util.Optional;

import edu.training.news_portal.beans.User;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.service.UserSecurity;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DoAuth implements Command {

	private final UserSecurity security = ServiceProvider.getInstance().getUserSecurity();

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		System.out.println("=== DoAuth: ПОПЫТКА ВХОДА ===");
		System.out.println("Email: " + email);
		System.out.println("Пароль получен: " + (password != null && !password.isEmpty()));

	
		if (email == null || email.trim().isEmpty()) {
			System.out.println("Ошибка: email пустой");
			response.sendRedirect("NewsPortalController?command=page_auth&error=empty_email");
			return;
		}

		if (password == null || password.trim().isEmpty()) {
			System.out.println("Ошибка: пароль пустой");
			response.sendRedirect("NewsPortalController?command=page_auth&error=empty_password");
			return;
		}

		try {
			System.out.println("Вызов security.signIn()...");
			Optional<User> maybeUser = security.signIn(email, password);
			System.out.println("security.signIn() вернул результат: " + (maybeUser != null ? "не null" : "null"));

			if (maybeUser.isEmpty()) {
				System.out.println("Пользователь не найден или неверный пароль");
				Optional<User> existingUser = security.findByEmail(email);
				if (existingUser.isEmpty()) {
					System.out.println("Email не найден в БД");
					response.sendRedirect("NewsPortalController?command=page_auth&error=user_not_found");
				} else {
					System.out.println("Email найден, но пароль неверный");
					response.sendRedirect("NewsPortalController?command=page_auth&error=wrong_password");
				}
				return;
			}

			User user = maybeUser.get();
			System.out.println("Пользователь найден: ID=" + user.getId() + ", roleId=" + user.getRoleId());

			if (user.getStatusId() == 2) {
				System.out.println("Пользователь заблокирован");
				response.sendRedirect("NewsPortalController?command=page_auth&error=blocked");
				return;
			}

			System.out.println("=== УСПЕШНЫЙ ВХОД ===");
			System.out.println("Email: " + user.getEmail());
			System.out.println("Role ID: " + user.getRoleId());

			HttpSession session = request.getSession(true);
			session.setAttribute("auth", user);
			session.setMaxInactiveInterval(30 * 60);

			String rememberMe = request.getParameter("remember-me");
			if (rememberMe != null && rememberMe.equals("on")) {
				Cookie cookie = new Cookie("remember-me", user.getEmail());
				cookie.setMaxAge(60 * 60 * 24 * 30);
				cookie.setPath("/");
				response.addCookie(cookie);
				System.out.println("Cookie remember-me установлен");
			}

			response.sendRedirect("NewsPortalController?command=page_news_list");

		} catch (ServiceException ex) {
			System.err.println("=== ServiceException в DoAuth ===");
			System.err.println("Сообщение: " + ex.getMessage());
			System.err.println("Причина: " + (ex.getCause() != null ? ex.getCause().getMessage() : "нет причины"));
			ex.printStackTrace();
			response.sendRedirect("NewsPortalController?command=page_auth&error=system");
		} catch (Exception ex) {
			System.err.println("=== Неожиданное исключение в DoAuth ===");
			System.err.println("Тип: " + ex.getClass().getName());
			System.err.println("Сообщение: " + ex.getMessage());
			ex.printStackTrace();
			response.sendRedirect("NewsPortalController?command=page_auth&error=system");
		}
	}
}
