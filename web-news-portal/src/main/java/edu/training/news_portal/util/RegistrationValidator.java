package edu.training.news_portal.util;

import java.util.regex.Pattern;
import edu.training.news_portal.beans.RegistrationInfo;

public class RegistrationValidator {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern NAME_PATTERN = Pattern.compile("^[А-ЯA-Z][а-яa-zёЁ-]{1,30}$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^.{6,}$");

    private static RegistrationValidator instance;

    private RegistrationValidator() {
    }

    public static RegistrationValidator getInstance() {
        if (instance == null) {
            instance = new RegistrationValidator();
        }
        return instance;
    }

    public boolean isValid(RegistrationInfo info) {
        if (info == null) {
            System.out.println("RegistrationInfo is null");
            return false;
        }

        boolean valid = isValidEmail(info.getEmail()) 
                && isValidPassword(info.getPassword()) 
                && isValidName(info.getName())
                && isValidSurname(info.getSurname());
        
        System.out.println("Validation result: " + valid);
        return valid;
    }

    public boolean isValidEmail(String email) {
        if (email == null || email.isBlank()) {
            System.out.println("Email is null or blank");
            return false;
        }
        boolean valid = EMAIL_PATTERN.matcher(email).matches();
        System.out.println("Email validation: " + email + " = " + valid);
        return valid;
    }

    public boolean isValidPassword(String password) {
        if (password == null || password.isBlank()) {
            System.out.println("Password is null or blank");
            return false;
        }
        boolean valid = PASSWORD_PATTERN.matcher(password).matches();
        System.out.println("Password validation: length=" + password.length() + " = " + valid);
        return valid;
    }

    public boolean isValidName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Name is null or blank");
            return false;
        }
        boolean valid = NAME_PATTERN.matcher(name).matches();
        System.out.println("Name validation: " + name + " = " + valid);
        return valid;
    }

    public boolean isValidSurname(String surname) {
        if (surname == null || surname.isBlank()) {
            System.out.println("Surname is null or blank");
            return false;
        }
        boolean valid = NAME_PATTERN.matcher(surname).matches();
        System.out.println("Surname validation: " + surname + " = " + valid);
        return valid;
    }
}
