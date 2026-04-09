<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Редактировать новость — BEAUTY</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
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
.navbar-dark .navbar-nav .nav-link:hover, .navbar-dark .navbar-nav .nav-link.active {
    color: var(--emerald-accent);
}
.navbar-dark.bg-transparent {
    background-color: rgba(255, 255, 255, 0.95) !important;
    backdrop-filter: blur(10px);
    border-bottom: 1px solid rgba(15, 92, 85, 0.1);
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.03);
}
.form-card {
    border: none;
    border-radius: 24px;
    overflow: hidden;
    background: white;
    box-shadow: var(--card-shadow);
    transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
    padding: 2rem;
}
.form-card:hover {
    transform: translateY(-5px);
    box-shadow: 0 15px 35px rgba(15, 92, 85, 0.12);
}
.form-title {
    color: var(--emerald);
    font-weight: 800;
    font-size: 1.8rem;
    letter-spacing: -0.5px;
    margin-bottom: 1.5rem;
    position: relative;
    display: inline-block;
}
.form-title::after {
    content: '';
    display: block;
    width: 60px;
    height: 3px;
    background: var(--emerald-accent);
    margin-top: 8px;
    border-radius: 3px;
}
.form-label {
    font-weight: 600;
    color: var(--text-main);
}
.form-control, .form-select {
    border-radius: 12px;
    padding: 0.75rem 1rem;
    border: 1px solid #e2e8f0;
    transition: all 0.3s ease;
}
.form-control:focus, .form-select:focus {
    border-color: var(--emerald-accent);
    box-shadow: 0 0 0 3px rgba(26, 188, 156, 0.1);
}
textarea.form-control {
    resize: vertical;
}
.readonly-field {
    background-color: #f7fafc;
    cursor: not-allowed;
}
.btn-emerald {
    background-color: var(--emerald-accent);
    border: none;
    color: white;
    font-weight: 600;
    padding: 0.75rem 2rem;
    border-radius: 40px;
    transition: all 0.3s ease;
}
.btn-emerald:hover {
    background-color: var(--emerald);
    transform: translateY(-2px);
}
.btn-outline-emerald {
    border: 1px solid var(--emerald-accent);
    background-color: transparent;
    color: var(--emerald-accent);
    font-weight: 600;
    padding: 0.75rem 2rem;
    border-radius: 40px;
    transition: all 0.3s ease;
}
.btn-outline-emerald:hover {
    background-color: var(--emerald-accent);
    color: white;
    transform: translateY(-2px);
}
.alert {
    border-radius: 16px;
    border: none;
}
.alert-danger {
    background-color: #fee2e2;
    color: #c53030;
}
.alert-success {
    background-color: #e6fffa;
    color: var(--emerald);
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
.btn-login {
    background-color: transparent;
    border: 1px solid var(--emerald);
    color: var(--emerald);
    font-weight: 500;
    transition: all 0.3s ease;
    padding: 0.375rem 0.75rem;
    font-size: 0.875rem;
    border-radius: 0.375rem;
}
.btn-login:hover {
    background-color: var(--emerald);
    color: white;
}
.btn-register {
    background-color: var(--emerald-accent);
    border: 1px solid var(--emerald-accent);
    color: white;
    font-weight: 600;
}
</style>
</head>
<body>

<header>
    <nav class="navbar navbar-expand-lg navbar-dark bg-transparent">
        <div class="container">
            <a class="navbar-brand" href="NewsPortalController?command=page_main">BEAUTY</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item"><a class="nav-link" href="NewsPortalController?command=page_main">Главная</a></li>
                    <li class="nav-item"><a class="nav-link" href="NewsPortalController?command=page_news_list">Новости</a></li>
                </ul>
                <div class="d-flex align-items-center">
                    <c:choose>
                        <c:when test="${not empty sessionScope.auth}">
                            <span class="me-3 text-dark">Привет, ${sessionScope.auth.name}!</span>
                            <div class="d-flex gap-2">
                                <a href="NewsPortalController?command=page_user_home" class="btn btn-login btn-sm">Кабинет</a>
                                <a href="NewsPortalController?command=do_logout" class="btn btn-login btn-sm">Выйти</a>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <a href="NewsPortalController?command=page_auth" class="btn btn-login btn-sm me-2">Войти</a>
                            <a href="NewsPortalController?command=page_registration" class="btn btn-register btn-sm">Регистрация</a>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </nav>
</header>

<main class="container my-5">
    <div class="row justify-content-center">
        <div class="col-lg-8 col-md-10">
            <div class="form-card">
                <h1 class="form-title"><i class="bi bi-pencil-square me-2"></i>Редактировать новость</h1>

                <!-- Отображение ошибки валидации или другой ошибки -->
                <c:if test="${not empty editError}">
                    <div class="alert alert-danger text-center">
                        <i class="bi bi-exclamation-triangle-fill me-2"></i> ${errorMessage}
                    </div>
                </c:if>

                <c:if test="${param.unauthorized == 'true'}">
                    <div class="alert alert-danger text-center">
                        <i class="bi bi-shield-lock-fill me-2"></i> У вас нет прав для редактирования этой новости.
                    </div>
                </c:if>

                <c:if test="${param.notFound == 'true'}">
                    <div class="alert alert-danger text-center">
                        <i class="bi bi-file-earmark-x-fill me-2"></i> Новость не найдена.
                    </div>
                </c:if>

                <form action="NewsPortalController" method="post">
                    <input type="hidden" name="command" value="do_edit_news">
                    <input type="hidden" name="id" value="${news.id}">

                    <div class="mb-4">
                        <label for="title" class="form-label"><i class="bi bi-type-h1 me-1"></i> Заголовок</label>
                        <input type="text" class="form-control" id="title" name="title" value="${news.title}" required maxlength="200">
                        <small class="text-muted">Максимум 200 символов</small>
                    </div>

                    <div class="mb-4">
                        <label for="author" class="form-label"><i class="bi bi-person me-1"></i> Автор(ы)</label>
                        <input type="text" class="form-control" id="author" name="author" value="${news.authorsText}" maxlength="200" placeholder="Имя автора (можно указать несколько через запятую)">
                        <small class="text-muted">Максимум 200 символов</small>
                    </div>

                    <div class="mb-4">
                        <label for="brief" class="form-label"><i class="bi bi-card-text me-1"></i> Краткое описание</label>
                        <textarea class="form-control" id="brief" name="brief" rows="4" required maxlength="500">${news.brief}</textarea>
                        <small class="text-muted">Максимум 500 символов</small>
                    </div>

                    <div class="mb-4">
                        <label for="contentPath" class="form-label"><i class="bi bi-link-45deg me-1"></i> Ссылка на полный текст</label>
                        <input type="text" class="form-control" id="contentPath" name="contentPath" value="${news.contentPath}" required>
                        <small class="text-muted">Путь к файлу или URL с полным содержанием новости</small>
                    </div>

                    <div class="mb-4">
                        <label for="status" class="form-label"><i class="bi bi-bookmark-star me-1"></i> Статус</label>
                        <select class="form-select" id="status" name="action">
                            <option value="draft" <c:if test="${news.statusId == 2}">selected</c:if>><i class="bi bi-pencil"></i> Черновик</option>
                            <option value="publish" <c:if test="${news.statusId == 1}">selected</c:if>><i class="bi bi-globe"></i> Опубликовать</option>
                        </select>
                        <small class="text-muted">Черновик виден только вам, опубликованная новость доступна всем</small>
                    </div>

                    <div class="mb-4">
                        <label class="form-label"><i class="bi bi-calendar3 me-1"></i> Дата публикации</label>
                        <input type="text" class="form-control readonly-field" value="${news.publishDate}" readonly disabled>
                        <small class="text-muted">Дата публикации (не редактируется)</small>
                    </div>

                    <div class="text-center mt-4 d-flex justify-content-center gap-3 flex-wrap">
                        <button type="submit" class="btn btn-emerald px-5"><i class="bi bi-check-lg me-2"></i>Сохранить изменения</button>
                        <a href="NewsPortalController?command=page_news_list" class="btn btn-outline-emerald px-5"><i class="bi bi-x-lg me-2"></i>Отмена</a>
                    </div>
                </form>
            </div>
        </div>
    </div>
</main>

<footer>
    <div class="container">
        <div class="footer-text">
            <p class="mb-1">&copy; 2026 BEAUTY. Все права защищены.</p>
            <p class="small opacity-75 mb-0">Премиальный новостной портал о красоте, моде и стиле</p>
        </div>
    </div>
</footer>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>