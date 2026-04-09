package edu.training.news_portal.web.impl;

import java.io.IOException;

import edu.training.news_portal.beans.User;
import edu.training.news_portal.web.Command;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class PageAddNews implements Command {
	
	@Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    request.setAttribute("defaultStatus", 2);
	    request.setAttribute("currentDate", java.time.LocalDate.now().toString());

	    HttpSession session = request.getSession(false);
	    if (session != null && session.getAttribute("auth") != null) {
	        User user = (User) session.getAttribute("auth");
	        String defaultAuthor = user.getName() + " " + user.getSurname();
	        request.setAttribute("defaultAuthor", defaultAuthor);
	    } else {
	        request.setAttribute("defaultAuthor", "");
	    }

	    request.getRequestDispatcher("WEB-INF/jsp/addNews.jsp").forward(request, response);
	}
}
