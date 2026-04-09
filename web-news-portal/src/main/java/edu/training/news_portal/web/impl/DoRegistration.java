package edu.training.news_portal.web.impl;

import java.io.IOException;

import edu.training.news_portal.beans.RegistrationInfo;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.service.UserSecurity;
import edu.training.news_portal.util.RegistrationValidator;
import edu.training.news_portal.util.ValidatorProvider;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DoRegistration implements Command {

	private final UserSecurity userSecurity = ServiceProvider.getInstance().getUserSecurity();
	private final RegistrationValidator validator = ValidatorProvider.getInstance().getRegistrationValidator();

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String name = request.getParameter("name");
		String surname = request.getParameter("surname");

		System.out.println("=== РЕГИСТРАЦИЯ ===");
		System.out.println("Email: " + email);
		System.out.println("Name: " + name);
		System.out.println("Surname: " + surname);
		System.out.println("Password length: " + (password != null ? password.length() : 0));

		if (email == null || email.trim().isEmpty()) {
			System.out.println("Ошибка: email пустой");
			response.sendRedirect("NewsPortalController?command=page_registration&registerError=true");
			return;
		}

		if (password == null || password.trim().isEmpty()) {
			System.out.println("Ошибка: password пустой");
			response.sendRedirect("NewsPortalController?command=page_registration&registerError=true");
			return;
		}

		if (name == null || name.trim().isEmpty()) {
			System.out.println("Ошибка: name пустой");
			response.sendRedirect("NewsPortalController?command=page_registration&registerError=true");
			return;
		}

		if (surname == null || surname.trim().isEmpty()) {
			System.out.println("Ошибка: surname пустой");
			response.sendRedirect("NewsPortalController?command=page_registration&registerError=true");
			return;
		}

		RegistrationInfo regInfo = new RegistrationInfo.RegBuilder().setEmail(email.trim()).setPassword(password)
				.setName(name.trim()).setSurname(surname.trim()).build();

		try {
			if (!validator.isValid(regInfo)) {
				System.out.println("Ошибка: данные не прошли валидацию");
				response.sendRedirect("NewsPortalController?command=page_registration&invalid_data=true");
				return;
			}

			if (userSecurity.findByEmail(email.trim()).isPresent()) {
				System.out.println("Ошибка: email уже существует: " + email);
				response.sendRedirect("NewsPortalController?command=page_registration&email_exists=true");
				return;
			}

			boolean success = userSecurity.signUp(regInfo);
			System.out.println("Результат регистрации: " + success);

			if (success) {
				System.out.println("Регистрация успешна!");
				response.sendRedirect("NewsPortalController?command=page_auth&after_reg=true");
			} else {
				System.out.println("Ошибка: регистрация не удалась");
				response.sendRedirect("NewsPortalController?command=page_registration&registerError=true");
			}

		} catch (ServiceException e) {
			System.err.println("ServiceException при регистрации:");
			e.printStackTrace();
			response.sendRedirect("NewsPortalController?command=page_registration&registerError=true");
		}
	}
}
