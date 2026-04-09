package edu.training.news_portal.beans;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class News implements Serializable {

	private static final long serialVersionUID = 1L;

	private int id;
	private String title;
	private String brief;
	private String contentPath;
	private String publishDate;
	private int statusId;
	private String content;
	private String authorsText;
	private LocalDateTime createdAt;

	public News() {
	}

	public News(String title, String brief, String contentPath, String publishDate, int statusId) {
		this.title = title;
		this.brief = brief;
		this.contentPath = contentPath;
		this.publishDate = publishDate;
		this.statusId = statusId;

	}

	public News(int id, String title, String brief, String contentPath, String publishDate, int statusId) {
		super();
		this.id = id;
		this.title = title;
		this.brief = brief;
		this.contentPath = contentPath;
		this.publishDate = publishDate;
		this.statusId = statusId;
	}

	public News(int id, String title, String content, String date) {
		this.id = id;
		this.title = title;
		this.content = content;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getBrief() {
		return brief;
	}

	public void setBrief(String brief) {
		this.brief = brief;
	}

	public String getContentPath() {
		return contentPath;
	}

	public void setContentPath(String contentPath) {
		this.contentPath = contentPath;
	}

	public String getPublishDate() {
		return publishDate;
	}

	public void setPublishDate(String publishDate) {
		this.publishDate = publishDate;
	}

	public int getStatusId() {
		return statusId;
	}

	public void setStatusId(int statusId) {
		this.statusId = statusId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getAuthorsText() {
		return authorsText;
	}

	public void setAuthorsText(String authorsText) {
		this.authorsText = authorsText;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public int hashCode() {
		return Objects.hash(authorsText, brief, content, contentPath, createdAt, id, publishDate, statusId, title);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		News other = (News) obj;
		return Objects.equals(authorsText, other.authorsText) && Objects.equals(brief, other.brief)
				&& Objects.equals(content, other.content) && Objects.equals(contentPath, other.contentPath)
				&& Objects.equals(createdAt, other.createdAt) && id == other.id
				&& Objects.equals(publishDate, other.publishDate) && statusId == other.statusId
				&& Objects.equals(title, other.title);
	}

	@Override
	public String toString() {
		return "News [id=" + id + ", title=" + title + ", brief=" + brief + ", contentPath=" + contentPath
				+ ", publishDate=" + publishDate + ", statusId=" + statusId + ", content=" + content + ", authorsText="
				+ authorsText + ", createdAt=" + createdAt + "]";
	}
}
