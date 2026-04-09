<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Сброс пароля — BEAUTY</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
    <style>
        :root {
            --emerald: #0f5c55;
            --emerald-accent: #1abc9c;
            --bg-light: #f9fbfa;
        }
        body {
            display: flex;
            flex-direction: column;
            min-height: 100vh;
            background-color: var(--bg-light);
            font-family: 'Segoe UI', system-ui, sans-serif;
        }
        .navbar-brand {
            font-weight: 800;
            font-size: 1.6rem;
            color: var(--emerald) !important;
        }
        .reset-card {
            border: none;
            border-radius: 18px;
            background: white;
            box-shadow: 0 5px 15px rgba(15, 92, 85, 0.08);
            padding: 2.5rem;
            max-width: 450px;
            width: 100%;
        }
        .section-title {
            color: var(--emerald);
            position: relative;
            display: inline-block;
            font-weight: 700;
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
        }
        .form-control:focus {
            border-color: var(--emerald-accent);
            box-shadow: 0 0 0 3px rgba(26, 188, 156, 0.2);
        }
        .btn-reset {
            background-color: var(--emerald-accent);
            border: none;
            color: white;
            font-weight: 600;
            padding: 0.75rem 1rem;
            border-radius: 10px;
            width: 100%;
        }
        .btn-reset:hover {
            background-color: var(--emerald);
        }
        footer {
            background: var(--emerald);
            color: white;
            padding: 1.5rem 0 1rem;
            margin-top: auto;
        }
        .alert {
            border-radius: 12px;
        }
        .password-requirements {
            font-size: 0.8rem;
            color: #718096;
            margin-bottom: 1rem;
            text-align: left;
        }
    </style>
</head>
<body>

<header>
    <nav class="navbar navbar-expand-lg navbar-dark bg-transparent">
        <div class="container">
            <a class="navbar-brand" href="NewsPortalController?command=page_main">BEAUTY</a>
        </div>
    </nav>
</header>

<main class="container d-flex align-items-center justify-content-center flex-grow-1 py-5">
    <div class="text-center">
        <h2 class="section-title">Создание нового пароля</h2>
        <div class="reset-card">
            
            <c:if test="${param.error eq 'empty_password'}">
                <div class="alert alert-warning">
                    <i class="bi bi-key-exclamation me-2"></i>
                    Пожалуйста, введите новый пароль.
                </div>
            </c:if>
            
            <c:if test="${param.error eq 'short_password'}">
                <div class="alert alert-warning">
                    <i class="bi bi-key-exclamation me-2"></i>
                    Пароль должен содержать минимум 6 символов.
                </div>
            </c:if>
            
            <c:if test="${param.error eq 'password_mismatch'}">
                <div class="alert alert-danger">
                    <i class="bi bi-x-circle-fill me-2"></i>
                    Пароли не совпадают.
                </div>
            </c:if>
            
            <c:if test="${param.error eq 'system'}">
                <div class="alert alert-danger">
                    <i class="bi bi-exclamation-triangle-fill me-2"></i>
                    Техническая ошибка. Попробуйте позже.
                </div>
            </c:if>
            
            <form action="NewsPortalController" method="POST">
                <input type="hidden" name="command" value="do_reset_password">
                <input type="hidden" name="token" value="${param.token}">
                
                <div class="mb-3">
                    <input type="password" name="password" class="form-control" 
                           placeholder="Новый пароль" required>
                </div>
                
                <div class="mb-3">
                    <input type="password" name="confirm_password" class="form-control" 
                           placeholder="Подтвердите пароль" required>
                </div>
                
                <div class="password-requirements">
                    <small>Пароль должен содержать минимум 6 символов</small>
                </div>
                
                <button type="submit" class="btn-reset">
                    <i class="bi bi-check-lg me-2"></i>Сохранить пароль
                </button>
            </form>
            
            <div class="mt-4">
                <a href="NewsPortalController?command=page_auth" class="text-muted">
                    <i class="bi bi-arrow-left me-1"></i>Вернуться ко входу
                </a>
            </div>
        </div>
    </div>
</main>

<footer>
    <div class="container text-center">
        <p class="mb-0">&copy; 2026 BEAUTY. Все права защищены.</p>
    </div>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>