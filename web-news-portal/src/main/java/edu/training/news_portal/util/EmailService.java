package edu.training.news_portal.util;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class EmailService {

	private static EmailService instance;

	private EmailService() {
	}

	public static EmailService getInstance() {
		if (instance == null) {
			instance = new EmailService();
		}
		return instance;
	}

	public void sendResetPasswordEmail(String toEmail, String resetLink) throws MessagingException {

		final String username = "admin@beauty.com";
		final String password = "123456";

		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");

		Session session = Session.getInstance(props, new Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(username, password);
			}
		});

		Message message = new MimeMessage(session);
		message.setFrom(new InternetAddress(username));
		message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
		message.setSubject("Восстановление пароля - BEAUTY");

		String htmlContent = "<!DOCTYPE html>" + "<html>" + "<head><meta charset='UTF-8'></head>"
				+ "<body style='font-family: Arial, sans-serif;'>"
				+ "<div style='max-width: 500px; margin: 0 auto; padding: 20px; background-color: #f9fbfa; border-radius: 10px;'>"
				+ "<h2 style='color: #0f5c55;'>Восстановление пароля</h2>"
				+ "<p>Вы запросили восстановление пароля на портале <strong>BEAUTY</strong>.</p>"
				+ "<p>Для сброса пароля нажмите на кнопку ниже:</p>" + "<a href='" + resetLink
				+ "' style='display: inline-block; padding: 10px 20px; background-color: #1abc9c; color: white; text-decoration: none; border-radius: 5px; margin: 15px 0;'>Сбросить пароль</a>"
				+ "<p>Ссылка действительна в течение 1 часа.</p>"
				+ "<p>Если вы не запрашивали восстановление пароля, просто проигнорируйте это письмо.</p>"
				+ "<hr style='border: none; border-top: 1px solid #e2e8f0; margin: 20px 0;'>"
				+ "<p style='color: #718096; font-size: 12px;'>© 2026 BEAUTY. Все права защищены.</p>" + "</div>"
				+ "</body>" + "</html>";

		message.setContent(htmlContent, "text/html; charset=utf-8");

		Transport.send(message);
		System.out.println("Email отправлен на: " + toEmail);
	}
}
