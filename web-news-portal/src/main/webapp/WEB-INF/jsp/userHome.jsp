<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Личный кабинет — BEAUTY</title>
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
            padding-top: 70px;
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

        .navbar-dark .navbar-nav .nav-link:hover,
        .navbar-dark .navbar-nav .nav-link.active {
            color: var(--emerald-accent);
        }

        .navbar-dark.bg-transparent {
            background-color: rgba(255, 255, 255, 0.95) !important;
            backdrop-filter: blur(10px);
            border-bottom: 1px solid rgba(15, 92, 85, 0.1);
            box-shadow: 0 2px 10px rgba(0,0,0,0.03);
        }

        .profile-card, .news-card {
            border: none;
            border-radius: 18px;
            overflow: hidden;
            background: white;
            box-shadow: var(--card-shadow);
            padding: 2rem;
            transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
        }

        .profile-card {
            max-width: 500px;
            width: 100%;
        }

        .news-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 15px 35px rgba(15, 92, 85, 0.12);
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

        .btn-primary-custom {
            background-color: var(--emerald-accent);
            border: 1px solid var(--emerald-accent);
            color: white;
            font-weight: 600;
            padding: 0.5rem 1rem;
            border-radius: 10px;
            transition: all 0.3s ease;
        }

        .btn-primary-custom:hover {
            background-color: var(--emerald);
            border-color: var(--emerald);
        }

        .btn-outline-custom {
            background-color: transparent;
            border: 1px solid var(--emerald-accent);
            color: var(--emerald-accent);
            font-weight: 600;
            padding: 0.5rem 1rem;
            border-radius: 10px;
            transition: all 0.3s ease;
            font-size: 0.875rem;
        }

        .btn-outline-custom:hover {
            background-color: var(--emerald-accent);
            color: white;
        }

        .btn-add-news {
            background-color: var(--emerald-accent);
            color: white;
            border: none;
            padding: 8px 20px;
            border-radius: 40px;
            font-weight: 600;
            transition: all 0.3s ease;
            text-decoration: none;
            display: inline-block;
            font-size: 0.9rem;
        }

        .btn-add-news:hover {
            background-color: var(--emerald);
            transform: translateY(-2px);
            color: white;
        }

        .page-header {
            margin-bottom: 2rem;
        }
        
        .page-title {
            color: var(--emerald);
            font-weight: 800;
            position: relative;
            display: inline-block;
            font-size: 1.8rem;
        }

        .page-title::after {
            content: '';
            display: block;
            width: 60px;
            height: 3px;
            background: var(--emerald-accent);
            margin: 8px auto 0;
            border-radius: 3px;
        }

        .user-avatar {
            width: 120px;
            height: 120px;
            border-radius: 50%;
            background: linear-gradient(135deg, var(--emerald-light), var(--emerald-accent));
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 2.5rem;
            color: white;
            font-weight: bold;
            margin: 0 auto 1.5rem;
            border: 4px solid white;
            box-shadow: var(--card-shadow);
        }

        .news-item {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 1rem 1.5rem;
            border-radius: 12px;
            margin-bottom: 1rem;
            background: white;
            border: 1px solid rgba(15, 92, 85, 0.1);
            transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
            cursor: pointer;
        }

        .news-item:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 25px rgba(15, 92, 85, 0.15);
            border-color: var(--emerald-accent);
        }

        .news-content {
            flex: 1;
        }

        .news-item h6 {
            color: var(--emerald);
            margin-bottom: 0.5rem;
            font-weight: 600;
            line-height: 1.4;
        }

        .news-date {
            color: var(--text-muted);
            font-size: 0.875rem;
            margin-top: 0.25rem;
        }

        .news-brief {
            color: var(--text-muted);
            font-size: 0.875rem;
            margin-top: 0.5rem;
            display: -webkit-box;
            -webkit-line-clamp: 2;
            -webkit-box-orient: vertical;
            overflow: hidden;
        }

        .news-actions {
            display: flex;
            gap: 0.5rem;
            margin-left: 1rem;
        }

        .btn-edit, .btn-delete {
            width: 32px;
            height: 32px;
            border-radius: 8px;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            text-decoration: none;
            transition: all 0.3s ease;
            color: white;
        }

        .btn-edit {
            background-color: #f4b400;
        }
        .btn-edit:hover {
            background-color: #e0a800;
        }

        .btn-delete {
            background-color: #e74c3c;
        }
        .btn-delete:hover {
            background-color: #c0392b;
        }

        .empty-news {
            text-align: center;
            padding: 2rem;
            color: var(--text-muted);
        }

        .user-info-item {
            padding: 0.75rem 0;
            border-bottom: 1px solid rgba(0, 0, 0, 0.05);
        }

        .user-info-item:last-child {
            border-bottom: none;
        }

        .user-info-label {
            font-weight: 600;
            color: var(--emerald);
            min-width: 120px;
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

        .btn-login {
            background-color: transparent;
            border: 1px solid var(--emerald);
            color: var(--emerald);
            font-weight: 500;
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

        @media (max-width: 576px) {
            .profile-card, .news-card {
                padding: 1.5rem;
                margin: 0 1rem;
            }
            .user-avatar {
                width: 80px;
                height: 80px;
                font-size: 1.8rem;
            }
            .news-item {
                flex-direction: column;
                text-align: center;
                padding: 1rem;
            }
            .news-actions {
                margin-left: 0;
                margin-top: 0.5rem;
            }
            .user-info-item {
                flex-direction: column;
                align-items: flex-start !important;
            }
            .page-title {
                font-size: 1.5rem;
            }
        }
    </style>
</head>
<body>

<!-- Header / Navbar -->
<header>
    <nav class="navbar navbar-expand-lg navbar-dark bg-transparent fixed-top">
        <div class="container">
            <a class="navbar-brand" href="NewsPortalController?command=page_main">BEAUTY</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="NewsPortalController?command=page_main">Главная</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="NewsPortalController?command=page_user_home">Личный кабинет</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="NewsPortalController?command=page_news_list">Новости</a>
                    </li>
                </ul>
                <div class="d-flex align-items-center">
                    <a href="NewsPortalController?command=do_logout" class="btn btn-sm btn-outline-custom me-2">Выйти</a>
                    <a href="NewsPortalController?command=page_main" class="btn btn-sm btn-outline-secondary">← На главную</a>
                </div>
            </div>
        </div>
    </nav>
</header>

<main class="container py-4">
    <div class="row justify-content-center">
        <div class="col-lg-10">
            <!-- Заголовок страницы -->
            <div class="d-flex justify-content-between align-items-center page-header">
                <h1 class="page-title mb-0">
                    <i class="bi bi-person-circle me-2"></i>Личный кабинет
                </h1>
            </div>

            <!-- Сообщения об успехе -->
            <c:if test="${param.profile_updated == 'true'}">
                <div class="alert alert-success text-center alert-dismissible fade show" role="alert">
                    <i class="bi bi-check-circle-fill me-2"></i> Профиль успешно обновлён!
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
            </c:if>
            <c:if test="${param.password_updated == 'true'}">
                <div class="alert alert-success text-center alert-dismissible fade show" role="alert">
                    <i class="bi bi-check-circle-fill me-2"></i> Пароль успешно изменён!
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
            </c:if>

            <div class="row">
                <!-- Профиль пользователя -->
                <div class="col-md-5 mb-4">
                    <div class="profile-card">
                        <div class="user-avatar">
                            <c:choose>
                                <c:when test="${not empty sessionScope.auth.name and fn:length(sessionScope.auth.name) > 0 and not empty sessionScope.auth.surname and fn:length(sessionScope.auth.surname) > 0}">
                                    ${fn:substring(sessionScope.auth.name, 0, 1)}${fn:substring(sessionScope.auth.surname, 0, 1)}
                                </c:when>
                                <c:otherwise>
                                    <i class="bi bi-person"></i>
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <h4 class="text-center mb-4">
                            <c:out value="${sessionScope.auth.name}"/> 
                            <c:out value="${sessionScope.auth.surname}"/>
                        </h4>
                        
                        <div class="user-info">
                            <div class="user-info-item d-flex justify-content-between align-items-center">
                                <span class="user-info-label">Email:</span>
                                <span><c:out value="${sessionScope.auth.email}"/></span>
                            </div>
                            <div class="user-info-item d-flex justify-content-between align-items-center">
                                <span class="user-info-label">Роль:</span>
                                <span>
                                    <c:choose>
                                        <c:when test="${sessionScope.auth.roleId == 5}">
                                            <span class="badge bg-danger">Супер-админ</span>
                                        </c:when>
                                        <c:when test="${sessionScope.auth.roleId == 1}">
                                            <span class="badge bg-danger">Администратор</span>
                                        </c:when>
                                        <c:when test="${sessionScope.auth.roleId == 4}">
                                            <span class="badge bg-warning text-dark">Модератор</span>
                                        </c:when>
                                        <c:when test="${sessionScope.auth.roleId == 2}">
                                            <span class="badge bg-success">Репортер</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-secondary">Пользователь</span>
                                        </c:otherwise>
                                    </c:choose>
                                </span>
                            </div>
                        </div>

                        <div class="d-grid gap-2 mt-4">
                            <a href="NewsPortalController?command=page_edit_profile" class="btn btn-primary-custom">
                                <i class="bi bi-pencil me-2"></i>Редактировать профиль
                            </a>
                            <a href="NewsPortalController?command=page_change_password" class="btn btn-outline-custom">
                                <i class="bi bi-key me-2"></i>Сменить пароль
                            </a>
                        </div>
                    </div>
                </div>

                <!-- Список новостей -->
                <div class="col-md-7 mb-4">
                    <div class="news-card h-100">
                        <div class="d-flex justify-content-between align-items-center mb-3">
                            <h5 class="section-title mb-0">
                                <i class="bi bi-newspaper me-2"></i>Все новости
                            </h5>
                            <c:if test="${not empty sessionScope.auth and (sessionScope.auth.roleId == 1 or sessionScope.auth.roleId == 2 or sessionScope.auth.roleId == 4 or sessionScope.auth.roleId == 5)}">
                                <a href="NewsPortalController?command=page_add_news" class="btn-add-news">
                                    <i class="bi bi-plus-lg me-2"></i>Добавить новость
                                </a>
                            </c:if>
                        </div>

                        <c:choose>
                            <c:when test="${not empty topNews}">
                                <c:forEach var="news" items="${topNews}">
                                    <div class="news-item" onclick="location.href='NewsPortalController?command=page_view_news&id=${news.id}'">
                                        <div class="news-content">
                                            <h6>
                                                <c:out value="${news.title}"/>
                                                <c:choose>
                                                    <c:when test="${news.statusId == 1}">
                                                        <span class="badge bg-success ms-2">Опубликовано</span>
                                                    </c:when>
                                                    <c:when test="${news.statusId == 2}">
                                                        <span class="badge bg-warning text-dark ms-2">Черновик</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge bg-secondary ms-2">Неизвестно</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </h6>
                                            <p class="news-brief"><c:out value="${news.brief}"/></p>
                                            <div class="news-date">
                                                <i class="bi bi-calendar3 me-1"></i>
                                                <fmt:parseDate value="${news.publishDate}" pattern="yyyy-MM-dd" var="parsedDate" />
                                                <fmt:formatDate value="${parsedDate}" pattern="dd MMMM yyyy" />
                                            </div>
                                        </div>
                                        <div class="news-actions">
                                            <c:if test="${canEditMap[news.id]}">
                                                <a href="NewsPortalController?command=page_edit_news&id=${news.id}" class="btn-edit" onclick="event.stopPropagation();" title="Редактировать">
                                                    <i class="bi bi-pencil"></i>
                                                </a>
                                                <a href="NewsPortalController?command=do_delete_news&id=${news.id}" class="btn-delete" onclick="event.stopPropagation(); return confirm('Удалить новость?');" title="Удалить">
                                                    <i class="bi bi-trash"></i>
                                                </a>
                                            </c:if>
                                        </div>
                                    </div>
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <div class="empty-news">
                                    <i class="bi bi-inbox"></i>
                                    <p class="mb-0">Пока нет новостей</p>
                                </div>
                            </c:otherwise>
                        </c:choose>

                        <c:if test="${not empty topNews}">
                            <div class="text-center mt-4">
                                <a href="NewsPortalController?command=page_news_list" class="btn btn-primary-custom">
                                    <i class="bi bi-list-ul me-2"></i>Все новости
                                </a>
                            </div>
                        </c:if>
                    </div>
                </div>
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