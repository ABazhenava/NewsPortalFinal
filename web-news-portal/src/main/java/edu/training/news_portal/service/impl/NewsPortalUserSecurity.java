package edu.training.news_portal.service.impl;

import java.util.Optional;
import edu.training.news_portal.beans.RegistrationInfo;
import edu.training.news_portal.beans.User;
import edu.training.news_portal.dao.DaoException;
import edu.training.news_portal.dao.DaoProvider;
import edu.training.news_portal.dao.PasswordResetDao;
import edu.training.news_portal.dao.UserDao;
import edu.training.news_portal.dao.constans.RoleStatusConstants;
import edu.training.news_portal.service.ServiceException;
import edu.training.news_portal.service.UserSecurity;
import edu.training.news_portal.util.RegistrationValidator;
import edu.training.news_portal.util.ValidatorProvider;

public class NewsPortalUserSecurity implements UserSecurity {

    private final UserDao userDao = DaoProvider.getInstance().getUserDao();
    private final PasswordResetDao passwordResetDao = DaoProvider.getInstance().getPasswordResetDao();
    private final RegistrationValidator validator = ValidatorProvider.getInstance().getRegistrationValidator();

    @Override
    public Optional<User> signIn(String email, String password) throws ServiceException {
        System.out.println("=== NewsPortalUserSecurity.signIn() ===");
        System.out.println("Email: " + email);
        System.out.println("Password: " + (password != null ? "получен (длина: " + password.length() + ")" : "null"));

        if (email == null || password == null || email.isBlank() || password.isBlank()) {
            System.out.println("Ошибка: Email или пароль пустые");
            throw new ServiceException("Email и пароль не могут быть пустыми");
        }

        try {
            System.out.println("Вызов userDao.checkControl()...");
            Optional<User> maybeUser = userDao.checkControl(email, password);
            System.out.println("userDao.checkControl() вернул результат: "
                    + (maybeUser.isPresent() ? "пользователь найден" : "пользователь НЕ найден"));

            if (maybeUser.isEmpty()) {
                System.out.println("Возвращаем Optional.empty() - пользователь не найден или пароль неверный");
                return Optional.empty();
            }

            User user = maybeUser.get();
            System.out.println("Пользователь найден. ID: " + user.getId() + ", RoleId: " + user.getRoleId()
                    + ", StatusId: " + user.getStatusId());

            if (user.getStatusId() == RoleStatusConstants.USER_STATUS_BLOCKED_ID) {
                System.out.println("Ошибка: Пользователь заблокирован (statusId = " + user.getStatusId() + ")");
                throw new ServiceException("Пользователь заблокирован");
            }

            System.out.println("Вход разрешен, возвращаем пользователя");
            return Optional.of(user);

        } catch (DaoException e) {
            System.err.println("=== DaoException в signIn ===");
            System.err.println("Сообщение: " + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("Ошибка входа пользователя: " + e.getMessage(), e);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            System.err.println("=== Неожиданное исключение в signIn ===");
            e.printStackTrace();
            throw new ServiceException("Неожиданная ошибка при входе: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean signUp(RegistrationInfo regInfo) throws ServiceException {
        System.out.println("=== NewsPortalUserSecurity.signUp() ===");
        System.out.println("Email: " + (regInfo != null ? regInfo.getEmail() : "null"));

        if (regInfo == null) {
            System.out.println("Ошибка: RegistrationInfo равен null");
            throw new ServiceException("Информация о регистрации не может быть пустой");
        }

        try {
            System.out.println("Валидация данных регистрации...");
            if (!validator.isValid(regInfo)) {
                System.out.println("Ошибка: данные не прошли валидацию");
                throw new ServiceException("Неверные данные регистрации");
            }

            System.out.println("Валидация пройдена, вызов userDao.registration()...");
            boolean result = userDao.registration(regInfo);
            System.out.println("Результат регистрации: " + result);
            return result;

        } catch (DaoException e) {
            System.err.println("=== DaoException в signUp ===");
            System.err.println("Сообщение: " + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("Ошибка регистрации пользователя: " + e.getMessage(), e);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            System.err.println("=== Неожиданное исключение в signUp ===");
            e.printStackTrace();
            throw new ServiceException("Неожиданная ошибка при регистрации: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<User> findByEmail(String email) throws ServiceException {
        System.out.println("=== NewsPortalUserSecurity.findByEmail() ===");
        System.out.println("Email: " + email);

        if (email == null || email.isBlank()) {
            System.out.println("Email пустой, возвращаем Optional.empty()");
            return Optional.empty();
        }

        try {
            System.out.println("Вызов userDao.findByEmail()...");
            Optional<User> result = userDao.findByEmail(email);
            System.out.println("Результат: " + (result.isPresent() ? "пользователь найден" : "пользователь НЕ найден"));
            return result;

        } catch (DaoException e) {
            System.err.println("=== DaoException в findByEmail ===");
            System.err.println("Сообщение: " + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("Ошибка поиска пользователя по email", e);
        } catch (Exception e) {
            System.err.println("=== Неожиданное исключение в findByEmail ===");
            e.printStackTrace();
            throw new ServiceException("Неожиданная ошибка при поиске пользователя: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<User> findById(int userId) throws ServiceException {
        System.out.println("=== NewsPortalUserSecurity.findById() ===");
        System.out.println("UserId: " + userId);

        try {
            System.out.println("Вызов userDao.findById()...");
            Optional<User> result = userDao.findById(userId);
            System.out.println("Результат: " + (result.isPresent() ? "пользователь найден" : "пользователь НЕ найден"));
            return result;

        } catch (DaoException e) {
            System.err.println("=== DaoException в findById ===");
            System.err.println("Сообщение: " + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("Ошибка поиска пользователя по id", e);
        } catch (Exception e) {
            System.err.println("=== Неожиданное исключение в findById ===");
            e.printStackTrace();
            throw new ServiceException("Неожиданная ошибка при поиске пользователя: " + e.getMessage(), e);
        }
    }

    @Override
    public void promoteFromUserToReporter(int userId) throws ServiceException {
        System.out.println("=== NewsPortalUserSecurity.promoteFromUserToReporter() ===");
        System.out.println("UserId: " + userId);

        if (userId <= 0) {
            System.out.println("Ошибка: ID пользователя должен быть положительным");
            throw new ServiceException("ID пользователя должен быть положительным");
        }

        try {
            System.out.println("Вызов userDao.promoteFromUserToReporter()...");
            userDao.promoteFromUserToReporter(userId);
            System.out.println("Повышение выполнено успешно");

        } catch (DaoException e) {
            System.err.println("=== DaoException в promoteFromUserToReporter ===");
            System.err.println("Сообщение: " + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("Не удалось повысить пользователя до репортера: " + e.getMessage(), e);
        } catch (Exception e) {
            System.err.println("=== Неожиданное исключение в promoteFromUserToReporter ===");
            e.printStackTrace();
            throw new ServiceException("Неожиданная ошибка при повышении пользователя: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean isRoleAdmin(int userId) throws ServiceException {
        System.out.println("=== NewsPortalUserSecurity.isRoleAdmin() ===");
        System.out.println("UserId: " + userId);

        try {
            System.out.println("Вызов userDao.isRoleAdmin()...");
            boolean result = userDao.isRoleAdmin(userId);
            System.out.println("Результат: " + result);
            return result;

        } catch (DaoException e) {
            System.err.println("=== DaoException в isRoleAdmin ===");
            System.err.println("Сообщение: " + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("Ошибка проверки роли администратора", e);
        } catch (Exception e) {
            System.err.println("=== Неожиданное исключение в isRoleAdmin ===");
            e.printStackTrace();
            throw new ServiceException("Неожиданная ошибка при проверке роли администратора: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean isRoleReporter(int userId, int newsId) throws ServiceException {
        System.out.println("=== NewsPortalUserSecurity.isRoleReporter() ===");
        System.out.println("UserId: " + userId + ", NewsId: " + newsId);

        try {
            System.out.println("Вызов userDao.isRoleReporter()...");
            boolean result = userDao.isRoleReporter(userId, newsId);
            System.out.println("Результат: " + result);
            return result;

        } catch (DaoException e) {
            System.err.println("=== DaoException в isRoleReporter ===");
            System.err.println("Сообщение: " + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("Ошибка проверки роли репортера", e);
        } catch (Exception e) {
            System.err.println("=== Неожиданное исключение в isRoleReporter ===");
            e.printStackTrace();
            throw new ServiceException("Неожиданная ошибка при проверке роли репортера: " + e.getMessage(), e);
        }
    }

    @Override
    public void sendPasswordResetLink(String email) throws ServiceException {
        System.out.println("=== NewsPortalUserSecurity.sendPasswordResetLink() ===");
        System.out.println("Email: " + email);

        if (email == null || email.isBlank()) {
            throw new ServiceException("Email не может быть пустым");
        }

        try {
            Optional<User> userOpt = userDao.findByEmail(email);
            if (userOpt.isEmpty()) {
                System.out.println("Email не найден, но не сообщаем об этом (безопасность)");
                return;
            }

            User user = userOpt.get();
            System.out.println("Пользователь найден: ID=" + user.getId());

            String token = java.util.UUID.randomUUID().toString();
            System.out.println("Сгенерирован токен: " + token);

            java.time.LocalDateTime expiryDate = java.time.LocalDateTime.now().plusHours(1);
            System.out.println("Токен действителен до: " + expiryDate);

            passwordResetDao.saveToken(user.getId(), token, expiryDate);
            System.out.println("Токен сохранен в БД");

            String resetLink = "http://localhost:8080/NewsPortalController?command=page_reset_password&token=" + token;
            System.out.println("==========================================");
            System.out.println("ССЫЛКА ДЛЯ СБРОСА ПАРОЛЯ (скопируйте и вставьте в браузер):");
            System.out.println(resetLink);
            System.out.println("==========================================");

        } catch (DaoException e) {
            System.err.println("=== DaoException в sendPasswordResetLink ===");
            System.err.println("Сообщение: " + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("Ошибка при отправке ссылки для сброса пароля: " + e.getMessage(), e);
        } catch (Exception e) {
            System.err.println("=== Неожиданное исключение в sendPasswordResetLink ===");
            e.printStackTrace();
            throw new ServiceException("Неожиданная ошибка при отправке ссылки: " + e.getMessage(), e);
        }
    }

    @Override
    public void resetPassword(String token, String newPassword) throws ServiceException {
        System.out.println("=== NewsPortalUserSecurity.resetPassword() ===");
        System.out.println("Token: " + token);

        if (token == null || token.isBlank()) {
            throw new ServiceException("Токен не может быть пустым");
        }

        if (newPassword == null || newPassword.length() < 6) {
            throw new ServiceException("Пароль должен содержать минимум 6 символов");
        }

        try {
            Optional<Integer> userIdOpt = passwordResetDao.findUserIdByToken(token);
            if (userIdOpt.isEmpty()) {
                System.out.println("Токен не найден или истек");
                throw new ServiceException("Недействительная или просроченная ссылка для сброса пароля");
            }

            int userId = userIdOpt.get();
            System.out.println("Найден userId по токену: " + userId);

            userDao.updatePassword(userId, newPassword);
            System.out.println("Пароль успешно обновлен");

            passwordResetDao.markTokenAsUsed(token);
            System.out.println("Токен отмечен как использованный");

            passwordResetDao.deleteExpiredTokens();
            System.out.println("Просроченные токены удалены");

        } catch (DaoException e) {
            System.err.println("=== DaoException в resetPassword ===");
            System.err.println("Сообщение: " + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("Ошибка при сбросе пароля: " + e.getMessage(), e);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            System.err.println("=== Неожиданное исключение в resetPassword ===");
            e.printStackTrace();
            throw new ServiceException("Неожиданная ошибка при сбросе пароля: " + e.getMessage(), e);
        }
    }

    @Override
    public void updateProfile(int userId, String name, String surname, String email) throws ServiceException {
        try {
            userDao.updateProfile(userId, name, surname, email);
        } catch (DaoException e) {
            throw new ServiceException("Ошибка обновления профиля", e);
        }
    }

    @Override
    public boolean checkPassword(int userId, String password) throws ServiceException {
        try {
            return userDao.checkPassword(userId, password);
        } catch (DaoException e) {
            throw new ServiceException("Ошибка проверки пароля", e);
        }
    }

    @Override
    public void updatePassword(int userId, String newPassword) throws ServiceException {
        System.out.println("=== NewsPortalUserSecurity.updatePassword() ===");
        System.out.println("userId: " + userId);
        try {
            userDao.updatePassword(userId, newPassword);
            System.out.println("Пароль успешно обновлён");
        } catch (DaoException e) {
            throw new ServiceException("Ошибка обновления пароля пользователя", e);
        }
    }
}
