<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Вход — BEAUTY</title>
<!-- Bootstrap CSS -->
<link
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
    rel="stylesheet">
<!-- Иконки Bootstrap -->
<link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
<style>
:root {
    --emerald: #0f5c55;
    --emerald-light: #3aa89d;
    --emerald-accent: #1abc9c;
    --bg-light: #f9fbfa;
    --text-main: #2d3748;
    --text-muted: #718096;
    --card-shadow: 0 5px 15px rgba(15, 92, 85, 0.08);
}

body {
    display: flex;
    flex-direction: column;
    min-height: 100vh;
    background-color: var(--bg-light);
    color: var(--text-main);
    font-family: 'Segoe UI', system-ui, sans-serif;
    line-height: 1.6;
}

.navbar-brand {
    font-weight: 800;
    font-size: 1.6rem;
    color: var(--emerald) !important;
    letter-spacing: -0.5px;
}

.navbar-dark .navbar-nav .nav-link {
    color: var(--text-main);
    font-weight: 500;
}

.navbar-dark .navbar-nav .nav-link:hover, .navbar-dark .navbar-nav .nav-link.active
    {
    color: var(--emerald-accent);
}

.navbar-dark.bg-transparent {
    background-color: rgba(255, 255, 255, 0.95) !important;
    backdrop-filter: blur(10px);
    border-bottom: 1px solid rgba(15, 92, 85, 0.1);
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.03);
}

.login-card {
    border: none;
    border-radius: 18px;
    overflow: hidden;
    background: white;
    box-shadow: var(--card-shadow);
    padding: 2.5rem;
    max-width: 450px;
    width: 100%;
}

.section-title {
    color: var(--emerald);
    position: relative;
    display: inline-block;
    font-weight: 700;
    letter-spacing: -0.5px;
    margin-bottom: 1.5rem;
}

.section-title::after {
    content: '';
    display: block;
    width: 60px;
    height: 3px;
    background: var(--emerald-accent);
    margin: 12px auto 0;
    border-radius: 3px;
}

.form-control {
    border: 1px solid #e2e8f0;
    padding: 0.75rem 1rem;
    border-radius: 10px;
    margin-bottom: 1rem;
    font-size: 1rem;
}

.form-control:focus {
    border-color: var(--emerald-accent);
    box-shadow: 0 0 0 3px rgba(26, 188, 156, 0.2);
}

.btn-login {
    background-color: var(--emerald-accent);
    border: 1px solid var(--emerald-accent);
    color: white;
    font-weight: 600;
    padding: 0.75rem 1rem;
    border-radius: 10px;
    width: 100%;
    font-size: 1.1rem;
    transition: all 0.3s ease;
}

.btn-login:hover {
    background-color: var(--emerald);
    border-color: var(--emerald);
}

.text-muted a {
    color: var(--emerald-accent) !important;
    text-decoration: none;
}

.text-muted a:hover {
    text-decoration: underline;
}

footer {
    background: var(--emerald);
    color: white;
    padding: 1.5rem 0 1rem;
    margin-top: auto;
    font-size: 0.85rem;
}

footer .footer-text {
    text-align: center;
}

footer a {
    color: #c2f0ea !important;
    text-decoration: none;
    transition: color 0.3s;
}

footer a:hover {
    color: white !important;
    text-decoration: underline;
}

.language-selector {
    min-width: 120px;
    border: 1px solid var(--emerald-light);
    color: var(--text-main);
    background-color: white;
}

@media ( max-width : 576px) {
    .login-card {
        padding: 1.5rem;
        margin: 0 1rem;
    }
}

/* Стили для разных типов ошибок */
.alert-danger {
    background-color: #fee2e2;
    color: #c53030;
    border-radius: 12px;
    border: none;
}

.alert-warning {
    background-color: #fef3c7;
    color: #92400e;
    border-radius: 12px;
    border: none;
}

.alert-info {
    background-color: #e0f2fe;
    color: #075985;
    border-radius: 12px;
    border: none;
}

.alert-success {
    background-color: #d1fae5;
    color: #065f46;
    border-radius: 12px;
    border: none;
}
</style>
</head>
<body>

    <!-- Header / Navbar -->
    <header>
        <nav class="navbar navbar-expand-lg navbar-dark bg-transparent">
            <div class="container">
                <a class="navbar-brand" href="NewsPortalController?command=page_main">BEAUTY</a>
                <button class="navbar-toggler" type="button"
                    data-bs-toggle="collapse" data-bs-target="#navbarNav">
                    <span class="navbar-toggler-icon"></span>
                </button>
                <div class="collapse navbar-collapse" id="navbarNav">
                    <ul class="navbar-nav me-auto">
                        <li class="nav-item"><a class="nav-link"
                            href="NewsPortalController?command=page_main">Главная</a></li>
                        <li class="nav-item"><a class="nav-link active"
                            href="NewsPortalController?command=page_auth">Вход</a></li>
                        <li class="nav-item"><a class="nav-link"
                            href="NewsPortalController?command=page_registration">Регистрация</a></li>
                    </ul>
                    <div class="d-flex align-items-center">
                        
                        <a href="NewsPortalController?command=page_main"
                            class="btn btn-sm btn-outline-secondary me-2">← На главную</a>
                    </div>
                </div>
            </div>
        </nav>
    </header>

    <!-- Login Section -->
    <main
        class="container d-flex align-items-center justify-content-center flex-grow-1 py-5">
        <div class="text-center">
            <h2 class="section-title">Войти в аккаунт</h2>
            <div class="login-card">

                <!-- ========== РАЗНЫЕ СООБЩЕНИЯ ОБ ОШИБКАХ ========== -->
                
                <!-- Пустой email -->
                <c:if test="${param.error eq 'empty_email'}">
                    <div class="alert alert-warning text-start">
                        <i class="bi bi-envelope-exclamation me-2"></i>
                        <strong>Поле "Email" не заполнено</strong><br>
                        Пожалуйста, введите ваш email адрес.
                    </div>
                </c:if>
                
                <!-- Пустой пароль -->
                <c:if test="${param.error eq 'empty_password'}">
                    <div class="alert alert-warning text-start">
                        <i class="bi bi-key-exclamation me-2"></i>
                        <strong>Поле "Пароль" не заполнено</strong><br>
                        Пожалуйста, введите ваш пароль.
                    </div>
                </c:if>
                
                <!-- Пользователь не найден -->
                <c:if test="${param.error eq 'user_not_found'}">
                    <div class="alert alert-danger text-start">
                        <i class="bi bi-person-x me-2"></i>
                        <strong>Пользователь не найден</strong><br>
                        Пользователь с таким email не зарегистрирован. 
                        <a href="NewsPortalController?command=page_registration" class="alert-link">Зарегистрируйтесь</a>.
                    </div>
                </c:if>
                
                <!-- Неверный пароль -->
                <c:if test="${param.error eq 'wrong_password'}">
                    <div class="alert alert-danger text-start">
                        <i class="bi bi-shield-lock me-2"></i>
                        <strong>Неверный пароль</strong><br>
                        Вы ввели неправильный пароль. Попробуйте еще раз или 
                        <a href="NewsPortalController?command=page_forgot_password" class="alert-link">восстановите пароль</a>.
                    </div>
                </c:if>
                
                <!-- Аккаунт заблокирован -->
                <c:if test="${param.error eq 'blocked'}">
                    <div class="alert alert-danger text-start">
                        <i class="bi bi-ban me-2"></i>
                        <strong>Аккаунт заблокирован</strong><br>
                        Ваш аккаунт был заблокирован. Обратитесь к администратору.
                    </div>
                </c:if>
                
                <!-- Системная ошибка -->
                <c:if test="${param.error eq 'system'}">
                    <div class="alert alert-danger text-start">
                        <i class="bi bi-exclamation-triangle-fill me-2"></i>
                        <strong>Техническая ошибка</strong><br>
                        Произошла ошибка на сервере. Пожалуйста, попробуйте позже.
                    </div>
                </c:if>
                
                <!-- Общая ошибка (для обратной совместимости) -->
                <c:if test="${param.authError eq 'true' and empty param.error}">
                    <div class="alert alert-danger text-start">
                        <i class="bi bi-exclamation-triangle-fill me-2"></i>
                        <strong>Ошибка входа</strong><br>
                        Неверный email или пароль. Попробуйте снова.
                    </div>
                </c:if>
                
                <!-- Сообщение о необходимости авторизации -->
                <c:if test="${param.message eq 'need_auth'}">
                    <div class="alert alert-info text-start">
                        <i class="bi bi-shield-lock-fill me-2"></i>
                        <strong>Требуется авторизация</strong><br>
                        Пожалуйста, войдите в аккаунт для доступа к этой странице.
                    </div>
                </c:if>

                <!-- Успешная регистрация -->
                <c:if test="${param.after_reg eq 'true'}">
                    <div class="alert alert-success text-start">
                        <i class="bi bi-check-circle-fill me-2"></i>
                        <strong>Регистрация прошла успешно!</strong><br>
                        Теперь вы можете войти в свой аккаунт.
                    </div>
                </c:if>

                <!-- Успешный сброс пароля -->
                <c:if test="${param.reset_success eq 'true'}">
                    <div class="alert alert-success text-start">
                        <i class="bi bi-check-circle-fill me-2"></i>
                        <strong>Пароль успешно изменен!</strong><br>
                        Теперь вы можете войти с новым паролем.
                    </div>
                </c:if>

                <!-- Форма входа -->
                <form action="NewsPortalController" method="POST" autocomplete="off">
                    <input type="hidden" name="command" value="do_auth" />
                    <div class="mb-3">
                        <input type="email" name="email" class="form-control"
                            placeholder="Email" required autocomplete="off" 
                            value="${param.email}">
                        <small class="text-muted">Введите ваш email</small>
                    </div>
                    <div class="mb-4">
                        <input type="password" name="password" class="form-control"
                            placeholder="Пароль" required autocomplete="off">
                        <small class="text-muted">Пароль должен содержать минимум 6 символов</small>
                    </div>
                    <div class="mb-3 form-check text-start">
                        <input type="checkbox" class="form-check-input" id="remember-me" name="remember-me">
                        <label class="form-check-label text-muted" for="remember-me">
                            Запомнить меня
                        </label>
                    </div>
                    <button type="submit" class="btn btn-login">Войти</button>
                </form>
                
                <div class="mt-4 text-muted">
                    <p class="mb-1">
                        Нет аккаунта? <a href="NewsPortalController?command=page_registration">Зарегистрируйтесь</a>
                    </p>
                    <p class="mb-0">
                        <a href="NewsPortalController?command=page_forgot_password" class="small">Забыли пароль?</a> | 
                        <a href="NewsPortalController?command=page_main" class="small">Вернуться на главную</a>
                    </p>
                </div>
            </div>
        </div>
    </main>

    <!-- Footer -->
    <footer>
        <div class="container">
            <div class="footer-text">
                <p class="mb-1">&copy; 2026 BEAUTY. Все права защищены.</p>
                <p class="small opacity-75 mb-0">Премиальный новостной портал о красоте, моде и стиле</p>
            </div>
        </div>
    </footer>
    
    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    
    <script>
        // Автоочистка сообщений об ошибках через 5 секунд
        setTimeout(function() {
            const alerts = document.querySelectorAll('.alert');
            alerts.forEach(alert => {
                if (!alert.querySelector('.alert-link')) {
                    alert.style.transition = 'opacity 0.5s';
                    alert.style.opacity = '0';
                    setTimeout(() => alert.remove(), 500);
                }
            });
        }, 5000);
    </script>
</body>
</html>