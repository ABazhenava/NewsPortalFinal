package edu.training.news_portal.util;

import edu.training.news_portal.beans.News;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public class NewsValidator {

	private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("uuuu-MM-dd")
			.withResolverStyle(ResolverStyle.STRICT);

	private static final int MAX_TITLE_LENGTH = 200;
	private static final int MAX_BRIEF_LENGTH = 500;

	public static final int STATUS_PUBLISHED = 1;
	public static final int STATUS_DRAFT = 2;

	private static final NewsValidator INSTANCE = new NewsValidator();

	private NewsValidator() {
	}

	public static NewsValidator getInstance() {
		return INSTANCE;
	}

	public boolean isValid(News news) {
		if (news == null) {
			return false;
		}

		return isValidTitle(news.getTitle()) && isValidBrief(news.getBrief())
				&& isValidContentPath(news.getContentPath()) && isValidPublishDate(news.getPublishDate())
				&& isValidStatusId(news.getStatusId());
	}

	public boolean isValidTitle(String title) {
		return title != null && !title.isBlank() && title.length() <= MAX_TITLE_LENGTH;
	}

	public boolean isValidBrief(String brief) {
		return brief != null && !brief.isBlank() && brief.length() <= MAX_BRIEF_LENGTH;
	}

	public boolean isValidContentPath(String contentPath) {
		return contentPath != null && !contentPath.isBlank();
	}

	public boolean isValidPublishDate(String publishDate) {
		if (publishDate == null || publishDate.isBlank()) {
			return false;
		}

		try {
			LocalDate.parse(publishDate, DATE_FORMAT);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isValidStatusId(int statusId) {

		return statusId == STATUS_DRAFT || statusId == STATUS_PUBLISHED;
	}

	public static String getStatusName(int statusId) {
		if (statusId == STATUS_PUBLISHED) {
			return "Опубликовано";
		} else if (statusId == STATUS_DRAFT) {
			return "Черновик";
		}
		return "Неизвестно";
	}
}
