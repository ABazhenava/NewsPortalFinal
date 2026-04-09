package edu.training.news_portal.web.listeners;

import java.sql.SQLException;

import edu.training.news_portal.dao.pool.ConnectionPool;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ConnectionPoolListener implements ServletContextListener {

	public ConnectionPoolListener() {
	}

	public void contextInitialized(ServletContextEvent sce) {
		ServletContext context = sce.getServletContext();

		try {

			ConnectionPool.getFirstInstance("jdbc:mysql://127.0.0.1:3306/nova_news1?useSSL=false", "root", "123456", 5);

		} catch (SQLException | ClassNotFoundException e) {
			String errorMessage = "Ошибка инициализации пула соединений. ";
			context.setAttribute("initializationError", errorMessage);
		}
	}

	public void contextDestroyed(ServletContextEvent sce) {
		try {
			ConnectionPool.getInstance().close();
		} catch (SQLException e) {
			throw new RuntimeException("Ошибка при закрытии пула соединений.");

		}
	}
}
