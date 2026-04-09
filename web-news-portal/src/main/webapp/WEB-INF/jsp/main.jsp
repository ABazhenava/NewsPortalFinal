<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Новостной портал — Красота</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Иконки Bootstrap -->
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

        .news-card {
            transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
            border: none;
            border-radius: 18px;
            overflow: hidden;
            background: white;
            box-shadow: var(--card-shadow);
            height: 100%;
        }

        .news-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 15px 35px rgba(15, 92, 85, 0.12);
        }

        .news-card .card-img-top {
            height: 220px;
            object-fit: cover;
            transition: transform 0.5s ease;
        }

        .news-card:hover .card-img-top {
            transform: scale(1.03);
        }

        .news-card .btn-outline-emerald {
            border-color: var(--emerald-accent);
            color: var(--emerald-accent);
            font-weight: 600;
        }

        .news-card .btn-outline-emerald:hover {
            background-color: var(--emerald-accent);
            color: white;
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

        .hero-section {
            background: linear-gradient(rgba(15, 92, 85, 0.6), rgba(15, 92, 85, 0.8)), url('https://via.placeholder.com/1920x500/1abc9c/ffffff?text=Beauty+Reimagined') center/cover no-repeat;
            color: white;
            padding: 30px 0;
            text-align: center;
            position: relative;
            overflow: hidden;
        }

        .hero-section::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: url("data:image/svg+xml,%3Csvg width='100' height='100' viewBox='0 0 100 100' xmlns='http://www.w3.org/2000/svg'%3E%3Cpath d='M11 18c3.866 0 7-3.134 7-7s-3.134-7-7-7-7 3.134-7 7 3.134 7 7 7zm48 25c3.866 0 7-3.134 7-7s-3.134-7-7-7-7 3.134-7 7 3.134 7 7 7zm-43-7c1.657 0 3-1.343 3-3s-1.343-3-3-3-3 1.343-3 3 1.343 3 3 3zm63 31c1.657 0 3-1.343 3-3s-1.343-3-3-3-3 1.343-3 3 1.343 3 3 3zM34 90c1.657 0 3-1.343 3-3s-1.343-3-3-3-3 1.343-3 3 1.343 3 3 3zm56-76c1.657 0 3-1.343 3-3s-1.343-3-3-3-3 1.343-3 3 1.343 3 3 3zM12 86c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm28-65c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm23-11c2.76 0 5-2.24 5-5s-2.24-5-5-5-5 2.24-5 5 2.24 5 5 5zm-6 60c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm29 22c2.76 0 5-2.24 5-5s-2.24-5-5-5-5 2.24-5 5 2.24 5 5 5zM32 63c2.76 0 5-2.24 5-5s-2.24-5-5-5-5 2.24-5 5 2.24 5 5 5zm57-13c2.76 0 5-2.24 5-5s-2.24-5-5-5-5 2.24-5 5 2.24 5 5 5zm-9-21c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zM60 91c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zM35 41c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zM12 60c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2z' fill='%23ffffff' fill-opacity='0.05' fill-rule='evenodd'/%3E%3C/svg%3E");
            opacity: 0.5;
        }

        .section-title {
            color: var(--emerald);
            position: relative;
            display: inline-block;
            font-weight: 700;
            letter-spacing: -0.5px;
            margin-bottom: 2.5rem;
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

        .btn-register:hover {
            background-color: var(--emerald);
            border-color: var(--emerald);
        }
        
        .pagination .page-link {
            color: var(--emerald);
            border: 1px solid #e2e8f0;
            border-radius: 8px;
            margin: 0 4px;
            transition: all 0.2s ease;
        }

        .pagination .page-link:hover {
            background-color: var(--emerald-accent);
            border-color: var(--emerald-accent);
            color: white;
        }

        .pagination .page-item.active .page-link {
            background-color: var(--emerald);
            border-color: var(--emerald);
            color: white;
        }

        .pagination .page-item.disabled .page-link {
            color: #cbd5e0;
            pointer-events: none;
        }

        @media (max-width: 768px) {
            .hero-section {
                padding: 80px 0;
            }
        }
    </style>
</head>
<body>

<!-- Header / Navbar -->
<header>
    <nav class="navbar navbar-expand-lg navbar-dark bg-transparent">
        <div class="container">
            <a class="navbar-brand" href="NewsPortalController?command=page_main">BEAUTY</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link active" href="NewsPortalController?command=page_main">Главная</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="NewsPortalController?command=page_news_list">Новости</a>
                    </li>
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

<!-- Hero Section -->
<section class="hero-section">
    <div class="container">
        <h1 class="display-4 fw-bold mb-3">Красота - это искусство</h1>
        <p class="lead fs-5">Откройте для себя последние тренды, советы экспертов и вдохновляющие истории</p>
    </div>
</section>

<!-- Main Content -->
<main class="container my-5">
    <div class="row g-4">
        <c:forEach var="news" items="${topNews}">
            <div class="col-md-4">
                <div class="card news-card h-100">
                    <div class="card-body d-flex flex-column">
                        <h5 class="card-title">${news.title}</h5>
                        <p class="card-text flex-grow-1">${news.brief}</p>
                        <a href="NewsPortalController?command=page_view_news&id=${news.id}" class="btn btn-outline-emerald mt-auto">Посмотреть новость полностью</a>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
    
    <!-- Пагинация -->
    <c:if test="${not empty totalPages and totalPages > 1}">
        <nav aria-label="Page navigation" class="mt-5">
            <ul class="pagination justify-content-center">
                <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                    <a class="page-link" href="NewsPortalController?command=page_main&page=${currentPage - 1}">
                        <i class="bi bi-chevron-left"></i>
                    </a>
                </li>
                <c:forEach begin="1" end="${totalPages}" var="i">
                    <li class="page-item ${i == currentPage ? 'active' : ''}">
                        <a class="page-link" href="NewsPortalController?command=page_main&page=${i}">${i}</a>
                    </li>
                </c:forEach>
                <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                    <a class="page-link" href="NewsPortalController?command=page_main&page=${currentPage + 1}">
                        <i class="bi bi-chevron-right"></i>
                    </a>
                </li>
            </ul>
        </nav>
        <p class="text-center text-muted mt-3">
            Страница ${currentPage} из ${totalPages} (всего ${totalItems} новостей)
        </p>
    </c:if>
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
</body>
</html>