package edu.training.news_portal.web.filters;

import java.io.IOException;
import java.util.Optional;

import edu.training.news_portal.beans.User;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.ServiceProvider;
import edu.training.news_portal.service.UserSecurity;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@WebFilter("/NewsPortalController")
public class RememberMeFilter extends HttpFilter {

	private static final long serialVersionUID = 1L;
	private final UserSecurity security = ServiceProvider.getInstance().getUserSecurity();

	public RememberMeFilter() {
		super();
	}

	public void destroy() {
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpSession session = ((HttpServletRequest) request).getSession(false);

		if (session != null && session.getAttribute("auth") != null) { // дальше
			chain.doFilter(request, response);
			return;
		}

		Cookie[] cookies = ((HttpServletRequest) request).getCookies();
		if (cookies == null) {
			chain.doFilter(request, response);
			return;
		}

		Cookie rememberMeCookie = findRememberMe(cookies);
		if (rememberMeCookie == null || rememberMeCookie.getValue().isBlank()) {
			chain.doFilter(request, response);
			return;
		}

		try {
			restoreUser(((HttpServletRequest) request), rememberMeCookie.getValue());
		} catch (ServiceException e) {
			throw new ServletException("Ошибка в RememberMeFilter при поиске пользователя по email:  ", e);
		}

		System.out.println("[RememberMeFilter] Передача запроса следующему фильтру/контроллеру");
		chain.doFilter(request, response);
		System.out.println("[RememberMeFilter] Возврат от следующего фильтра/контроллера");

	}

	private Cookie findRememberMe(Cookie[] cookies) {
		for (Cookie c : cookies) {
			if ("remember-me".equals(c.getName())) {
				return c;
			}
		}
		return null;
	}

	private void restoreUser(HttpServletRequest request, String email) throws ServiceException {
		Optional<User> maybeUser = security.findByEmail(email);
		if (maybeUser.isPresent()) {
			HttpSession session = request.getSession(true);
			session.setAttribute("auth", maybeUser.get());
		}
	}

	public void init(FilterConfig fConfig) throws ServletException {
	}
}
