package edu.training.news_portal.beans;

import java.time.LocalDateTime;
import java.util.Objects;

public class PasswordResetToken {
	private int id;
	private int userId;
	private String token;
	private LocalDateTime expiryDate;
	private boolean used;
	private LocalDateTime createdAt;

	public PasswordResetToken() {
	}

	public PasswordResetToken(int userId, String token, LocalDateTime expiryDate) {
		this.userId = userId;
		this.token = token;
		this.expiryDate = expiryDate;
		this.used = false;
		this.createdAt = LocalDateTime.now();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public LocalDateTime getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDateTime expiryDate) {
		this.expiryDate = expiryDate;
	}

	public boolean isUsed() {
		return used;
	}

	public void setUsed(boolean used) {
		this.used = used;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public boolean isValid() {
		return !used && LocalDateTime.now().isBefore(expiryDate);
	}

	@Override
	public int hashCode() {
		return Objects.hash(createdAt, expiryDate, id, token, used, userId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PasswordResetToken other = (PasswordResetToken) obj;
		return Objects.equals(createdAt, other.createdAt) && Objects.equals(expiryDate, other.expiryDate)
				&& id == other.id && Objects.equals(token, other.token) && used == other.used && userId == other.userId;
	}

	@Override
	public String toString() {
		return "PasswordResetToken [id=" + id + ", userId=" + userId + ", token=" + token + ", expiryDate=" + expiryDate
				+ ", used=" + used + ", createdAt=" + createdAt + "]";
	}
}
