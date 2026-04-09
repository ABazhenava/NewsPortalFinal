<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Новости — BEAUTY</title>
    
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
            padding-top: 80px; /* отступ сверху для фиксированной шапки */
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
            display: flex;
            flex-direction: column;
        }

        .news-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 15px 35px rgba(15, 92, 85, 0.12);
        }

        .card-body {
            padding: 1.5rem;
            flex: 1;
            display: flex;
            flex-direction: column;
        }

        .card-title {
            font-weight: 700;
            font-size: 1.2rem;
            color: var(--text-main);
            margin-bottom: 0.75rem;
            line-height: 1.4;
        }

        .card-text {
            color: var(--text-muted);
            font-size: 0.9rem;
            margin-bottom: 1.25rem;
            flex: 1;
        }

        .card-footer {
            background-color: transparent;
            border-top: 1px solid #eef2f0;
            color: var(--text-muted);
            font-size: 0.8rem;
            padding: 0.75rem 1.5rem;
        }

        .btn-emerald {
            background-color: var(--emerald-accent);
            border: none;
            color: white;
            font-weight: 600;
            transition: all 0.3s ease;
            padding: 0.5rem 1.25rem;
            border-radius: 30px;
        }

        .btn-emerald:hover {
            background-color: var(--emerald);
            transform: translateY(-2px);
            color: white;
        }

        .btn-warning, .btn-danger {
            width: 32px;
            height: 32px;
            border-radius: 8px;
            display: inline-flex;
            align-items: center;
            justify-content: center;
        }

        .pagination {
            margin-top: 7rem;     /* увеличил отступ сверху */
            margin-bottom: 0,5rem;   /* добавил отступ снизу */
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

        .language-selector {
            min-width: 100px;
            border: 1px solid var(--emerald-light);
            color: var(--text-main);
            background-color: white;
            font-size: 0.875rem;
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

        @media (max-width: 768px) {
            body {
                padding-top: 70px;
            }
            .card-title {
                font-size: 1rem;
            }
            .pagination {
                margin-top: 2rem;
                margin-bottom: 1.5rem;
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
                        <a class="nav-link active" href="NewsPortalController?command=page_news_list">Новости</a>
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

<main class="container">
    
    <c:if test="${param.error == 'unauthorized'}">
        <div class="alert alert-danger text-center">
            <i class="bi bi-shield-lock-fill me-2"></i> У вас нет прав для выполнения этого действия.
        </div>
    </c:if>
    <c:if test="${param.error == 'true'}">
        <div class="alert alert-danger text-center">
            <i class="bi bi-exclamation-triangle-fill me-2"></i> Произошла ошибка. Попробуйте позже.
        </div>
    </c:if>
    <c:if test="${param.added == 'true'}">
        <div class="alert alert-success text-center">
            <i class="bi bi-check-circle-fill me-2"></i> Новость успешно добавлена!
        </div>
    </c:if>
    <c:if test="${param.updated == 'true'}">
        <div class="alert alert-success text-center">
            <i class="bi bi-check-circle-fill me-2"></i> Новость успешно обновлена.
        </div>
    </c:if>
    <c:if test="${param.deleted == 'true'}">
        <div class="alert alert-success text-center">
            <i class="bi bi-check-circle-fill me-2"></i> Новость успешно удалена.
        </div>
    </c:if>

    <div class="d-flex justify-content-between align-items-center page-header">
        <h1 class="page-title mb-0">
            <i class="bi bi-newspaper me-2"></i>Все новости
        </h1>
        <c:if test="${not empty sessionScope.auth and (sessionScope.auth.roleId == 1 or sessionScope.auth.roleId == 2)}">
            <a href="NewsPortalController?command=page_add_news" class="btn-add-news">
                <i class="bi bi-plus-lg me-2"></i>Добавить новость
            </a>
        </c:if>
    </div>

    <div class="row g-4">
        <c:forEach var="news" items="${newsList}">
            <div class="col-md-6 col-lg-4">
                <div class="news-card">
                    <div class="card-body">
                        <h5 class="card-title">${news.title}</h5>
                        <p class="card-text">${news.brief}</p>
                        <div class="d-flex justify-content-between align-items-center mt-auto">
                            <a href="NewsPortalController?command=page_view_news&id=${news.id}" 
                               class="btn btn-emerald btn-sm">
                                <i class="bi bi-eye me-1"></i>Читать
                            </a>
                            <c:if test="${not empty sessionScope.auth and (sessionScope.auth.roleId == 1 or sessionScope.auth.roleId == 2)}">
                                <div class="d-flex gap-2">
                                    <a href="NewsPortalController?command=page_edit_news&id=${news.id}" 
                                       class="btn btn-warning btn-sm" title="Редактировать">
                                        <i class="bi bi-pencil"></i>
                                    </a>
                                    <a href="NewsPortalController?command=do_delete_news&id=${news.id}" 
                                       class="btn btn-danger btn-sm" 
                                       onclick="return confirm('Удалить новость?');" title="Удалить">
                                        <i class="bi bi-trash"></i>
                                    </a>
                                </div>
                            </c:if>
                        </div>
                    </div>
                    <div class="card-footer">
                        <i class="bi bi-calendar3 me-1"></i>
                        <fmt:parseDate value="${news.publishDate}" pattern="yyyy-MM-dd" var="parsedDate" />
                        <fmt:formatDate value="${parsedDate}" pattern="dd MMMM yyyy" />
                    </div>
                </div>
                <c:if test="${not empty news.authorsText}">
    <div class="small text-muted mt-1">
        <i class="bi bi-person"></i> ${news.authorsText}
    </div>
</c:if>
            </div>
        </c:forEach>
        
        <c:if test="${empty newsList}">
            <div class="col-12 text-center py-5">
                <i class="bi bi-inbox" style="font-size: 4rem; color: var(--text-muted);"></i>
                <p class="text-muted mt-3">Новостей пока нет</p>
                <c:if test="${not empty sessionScope.auth and (sessionScope.auth.roleId == 1 or sessionScope.auth.roleId == 2)}">
                    <a href="NewsPortalController?command=page_add_news" class="btn-add-news mt-3">
                        <i class="bi bi-plus-lg me-2"></i>Добавить первую новость
                    </a>
                </c:if>
            </div>
        </c:if>
    </div>

    <c:if test="${not empty totalPages and totalPages > 1}">
        <nav aria-label="News pagination">
            <ul class="pagination justify-content-center">
                <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                    <a class="page-link" href="NewsPortalController?command=page_news_list&page=${currentPage - 1}">
                        <i class="bi bi-chevron-left"></i>
                    </a>
                </li>
                <c:forEach begin="1" end="${totalPages}" var="i">
                    <li class="page-item ${i == currentPage ? 'active' : ''}">
                        <a class="page-link" href="NewsPortalController?command=page_news_list&page=${i}">${i}</a>
                    </li>
                </c:forEach>
                <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                    <a class="page-link" href="NewsPortalController?command=page_news_list&page=${currentPage + 1}">
                        <i class="bi bi-chevron-right"></i>
                    </a>
                </li>
            </ul>
        </nav>
        <p class="text-center text-muted mt-3">
            <i class="bi bi-info-circle me-1"></i>Страница ${currentPage} из ${totalPages} 
            <c:if test="${not empty totalItems}">(всего ${totalItems} новостей)</c:if>
        </p>
    </c:if>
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