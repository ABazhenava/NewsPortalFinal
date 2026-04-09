<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Смена пароля — BEAUTY</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
    <style>
        :root { --emerald: #0f5c55; --emerald-accent: #1abc9c; --bg-light: #f9fbfa; }
        body { background-color: var(--bg-light); font-family: 'Segoe UI', sans-serif; }
        .card { max-width: 500px; margin: 50px auto; border-radius: 18px; box-shadow: 0 5px 15px rgba(15,92,85,0.08); }
        .btn-primary { background-color: var(--emerald-accent); border: none; }
        .btn-primary:hover { background-color: var(--emerald); }
    </style>
</head>
<body>
<div class="container">
    <div class="card p-4">
        <h3 class="text-center mb-4" style="color: var(--emerald);">Смена пароля</h3>
        
        <c:if test="${param.error == 'empty_fields'}">
            <div class="alert alert-warning">Заполните все поля.</div>
        </c:if>
        <c:if test="${param.error == 'short_password'}">
            <div class="alert alert-warning">Новый пароль должен быть не менее 6 символов.</div>
        </c:if>
        <c:if test="${param.error == 'password_mismatch'}">
            <div class="alert alert-danger">Новый пароль и подтверждение не совпадают.</div>
        </c:if>
        <c:if test="${param.error == 'wrong_old_password'}">
            <div class="alert alert-danger">Старый пароль введён неверно.</div>
        </c:if>
        <c:if test="${param.error == 'system'}">
            <div class="alert alert-danger">Техническая ошибка. Попробуйте позже.</div>
        </c:if>

        <form action="NewsPortalController" method="post">
            <input type="hidden" name="command" value="do_change_password">
            <div class="mb-3">
                <label class="form-label">Старый пароль</label>
                <input type="password" name="old_password" class="form-control" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Новый пароль</label>
                <input type="password" name="new_password" class="form-control" required>
                <small class="text-muted">Минимум 6 символов</small>
            </div>
            <div class="mb-3">
                <label class="form-label">Подтверждение нового пароля</label>
                <input type="password" name="confirm_password" class="form-control" required>
            </div>
            <div class="d-flex justify-content-between">
                <button type="submit" class="btn btn-primary px-4">Сохранить</button>
                <a href="NewsPortalController?command=page_user_home" class="btn btn-secondary">Отмена</a>
            </div>
        </form>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>