package edu.training.news_portal.beans;

import java.util.Objects;

public class RegistrationInfo {

	private final String email;
	private final String password;
	private final String name;
	private final String surname;

	private RegistrationInfo(RegBuilder builder) {

		email = builder.getEmail();
		password = builder.getPassword();
		name = builder.getName();
		surname = builder.getSurname();
	}

	public String getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}

	public String getName() {
		return name;
	}

	public String getSurname() {
		return surname;
	}

	@Override
	public int hashCode() {
		return Objects.hash(email, name, password, surname);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RegistrationInfo other = (RegistrationInfo) obj;
		return Objects.equals(email, other.email) && Objects.equals(name, other.name)
				&& Objects.equals(password, other.password) && Objects.equals(surname, other.surname);
	}

	public static class RegBuilder implements Builder<RegistrationInfo> {

		private String email;
		private String password;
		private String name;
		private String surname;

		public RegBuilder() {
		}

		public RegBuilder setEmail(String email) {
			this.email = email;
			return this;
		}

		public RegBuilder setPassword(String password) {
			this.password = password;
			return this;
		}

		public RegBuilder setName(String name) {
			this.name = name;
			return this;
		}

		public RegBuilder setSurname(String surname) {
			this.surname = surname;
			return this;
		}

		public String getEmail() {
			return email;
		}

		public String getPassword() {
			return password;
		}

		public String getName() {
			return name;
		}

		public String getSurname() {
			return surname;
		}

		@Override
		public RegistrationInfo build() {
			return new RegistrationInfo(this);
		}
	}
}
