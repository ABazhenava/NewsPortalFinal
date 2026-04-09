<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Редактировать профиль — BEAUTY</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
    <style>
        :root {
            --emerald: #0f5c55;
            --emerald-accent: #1abc9c;
            --bg-light: #f9fbfa;
        }
        body {
            background-color: var(--bg-light);
            font-family: 'Segoe UI', system-ui, sans-serif;
        }
        .navbar-brand {
            font-weight: 800;
            font-size: 1.6rem;
            color: var(--emerald) !important;
        }
        .profile-card {
            max-width: 500px;
            margin: 50px auto;
            background: white;
            border-radius: 18px;
            padding: 2rem;
            box-shadow: 0 5px 15px rgba(15, 92, 85, 0.08);
        }
        .btn-emerald {
            background-color: var(--emerald-accent);
            color: white;
            font-weight: 600;
            border: none;
            padding: 10px 30px;
            border-radius: 40px;
        }
        .btn-emerald:hover {
            background-color: var(--emerald);
        }
        footer {
            background: var(--emerald);
            color: white;
            padding: 1.5rem 0;
            margin-top: auto;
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

<main>
    <div class="container">
        <div class="profile-card">
            <h2 class="text-center mb-4" style="color: var(--emerald);">Редактировать профиль</h2>
            
            <c:if test="${param.error == 'invalid_data'}">
                <div class="alert alert-danger">Неверные данные. Проверьте имя, фамилию и email.</div>
            </c:if>
            <c:if test="${param.error == 'email_exists'}">
                <div class="alert alert-warning">Пользователь с таким email уже существует.</div>
            </c:if>
            <c:if test="${param.error == 'system'}">
                <div class="alert alert-danger">Техническая ошибка. Попробуйте позже.</div>
            </c:if>
            
            <form action="NewsPortalController" method="post">
                <input type="hidden" name="command" value="do_edit_profile">
                
                <div class="mb-3">
                    <label class="form-label">Имя</label>
                    <input type="text" name="name" class="form-control" value="${user.name}" required>
                </div>
                
                <div class="mb-3">
                    <label class="form-label">Фамилия</label>
                    <input type="text" name="surname" class="form-control" value="${user.surname}" required>
                </div>
                
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" name="email" class="form-control" value="${user.email}" required>
                </div>
                
                <div class="text-center mt-4">
                    <button type="submit" class="btn-emerald px-4">Сохранить изменения</button>
                    <a href="NewsPortalController?command=page_user_home" class="btn btn-outline-secondary ms-2">Отмена</a>
                </div>
            </form>
        </div>
    </div>
</main>

<footer class="text-center">
    <div class="container">
        <p class="mb-0">&copy; 2026 BEAUTY. Все права защищены.</p>
    </div>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>