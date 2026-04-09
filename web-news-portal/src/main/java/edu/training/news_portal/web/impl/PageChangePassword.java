package edu.training.news_portal.web.impl;

import java.io.IOException;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class PageChangePassword implements Command {

	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("auth") == null) {
			response.sendRedirect("NewsPortalController?command=page_auth&message=need_auth");
			return;
		}

		request.getRequestDispatcher("WEB-INF/jsp/changePassword.jsp").forward(request, response);
	}
}
