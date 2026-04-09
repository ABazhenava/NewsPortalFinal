<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>${news.title}— BEAUTY</title>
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

/* Карточка новости */
.news-card {
	border: none;
	border-radius: 24px;
	overflow: hidden;
	background: white;
	box-shadow: var(--card-shadow);
	transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
}

.news-card:hover {
	transform: translateY(-5px);
	box-shadow: 0 15px 35px rgba(15, 92, 85, 0.12);
}

/* Заголовок новости */
.news-title {
	color: var(--emerald);
	font-weight: 800;
	font-size: 2.2rem;
	letter-spacing: -0.5px;
	margin-bottom: 1.5rem;
	position: relative;
	padding-bottom: 1rem;
}

.news-title::after {
	content: '';
	display: block;
	width: 80px;
	height: 3px;
	background: var(--emerald-accent);
	margin-top: 12px;
	border-radius: 3px;
}

/* Изображение */
.news-image-wrapper {
	overflow: hidden;
	max-height: 450px;
	background: linear-gradient(135deg, var(--bg-light), #fff);
}

.news-image {
	width: 100%;
	height: auto;
	object-fit: cover;
	transition: transform 0.5s ease;
}

.news-card:hover .news-image {
	transform: scale(1.02);
}

/* Контент */
.card-text {
	color: var(--text-main);
	font-size: 1rem;
	line-height: 1.7;
	margin-bottom: 1rem;
}

.content-text {
	font-size: 1rem;
	white-space: pre-line;
}

/* Нижняя часть */
.news-footer {
	display: flex;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 1rem;
	font-size: 0.85rem;
	color: var(--text-muted);
	border-top: 1px solid #eef2f0;
	padding-top: 1rem;
	margin-top: 1.5rem;
}

/* Кнопки */
.btn-emerald {
	background-color: var(--emerald-accent);
	border: none;
	color: white;
	font-weight: 600;
	padding: 0.5rem 1.5rem;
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
	padding: 0.5rem 1.5rem;
	border-radius: 40px;
	transition: all 0.3s ease;
}

.btn-outline-emerald:hover {
	background-color: var(--emerald-accent);
	color: white;
	transform: translateY(-2px);
}

.btn-warning {
	background-color: #f4b400;
	border: none;
	color: white;
	font-weight: 500;
	border-radius: 40px;
	padding: 0.5rem 1.5rem;
}

.btn-warning:hover {
	background-color: #e0a800;
	transform: translateY(-2px);
}

.btn-danger {
	background-color: #d62828;
	border: none;
	font-weight: 500;
	border-radius: 40px;
	padding: 0.5rem 1.5rem;
}

.btn-danger:hover {
	background-color: #bb2121;
	transform: translateY(-2px);
}

.btn-secondary {
	background-color: #94a3b8;
	border: none;
	border-radius: 40px;
	padding: 0.5rem 1.5rem;
}

.btn-secondary:hover {
	background-color: #64748b;
	transform: translateY(-2px);
}

/* Alert */
.alert {
	border-radius: 16px;
	border: none;
}

.alert-danger {
	background-color: #fee2e2;
	color: #c53030;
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

.btn-register:hover {
	background-color: var(--emerald);
	border-color: var(--emerald);
}

@media ( max-width : 768px) {
	.news-title {
		font-size: 1.6rem;
	}
}
</style>
</head>
<body>

	<!-- Header / Navbar -->
	<header>
		<nav class="navbar navbar-expand-lg navbar-dark bg-transparent">
			<div class="container">
				<a class="navbar-brand"
					href="NewsPortalController?command=page_main">BEAUTY</a>
				<button class="navbar-toggler" type="button"
					data-bs-toggle="collapse" data-bs-target="#navbarNav">
					<span class="navbar-toggler-icon"></span>
				</button>
				<div class="collapse navbar-collapse" id="navbarNav">
					<ul class="navbar-nav me-auto">
						<li class="nav-item"><a class="nav-link"
							href="NewsPortalController?command=page_main">Главная</a></li>
						<li class="nav-item"><a class="nav-link"
							href="NewsPortalController?command=page_news_list">Новости</a></li>
					</ul>
					<div class="d-flex align-items-center">
						<form class="d-flex me-3" action="NewsPortalController"
							method="GET">
							<c:choose>
								<c:when test="${not empty sessionScope.auth}">
									<span class="me-3 text-dark">Привет,
										${sessionScope.auth.name}!</span>
									<c:if
										test="${sessionScope.auth.roleId == 1 || sessionScope.auth.roleId == 2}">
										<a href="NewsPortalController?command=page_add_news"
											class="btn btn-emerald btn-sm me-2"> <i
											class="bi bi-plus-lg"></i> Добавить
										</a>
									</c:if>
									<a href="NewsPortalController?command=page_user_home"
										class="btn btn-outline-emerald btn-sm me-2">Кабинет</a>
									<a href="NewsPortalController?command=do_logout"
										class="btn btn-login btn-sm">Выйти</a>
								</c:when>
								<c:otherwise>
									<a href="NewsPortalController?command=page_auth"
										class="btn btn-login btn-sm me-2">Войти</a>
									<a href="NewsPortalController?command=page_registration"
										class="btn btn-register btn-sm">Регистрация</a>
								</c:otherwise>
							</c:choose>
					</div>
				</div>
			</div>
		</nav>
	</header>

	<!-- Main Content -->
	<main class="container my-5">

		<!-- Ошибка -->
		<c:if test="${param.notFound == 'true'}">
			<div class="alert alert-danger text-center shadow-sm">
				<i class="bi bi-exclamation-triangle-fill me-2"></i> Новость не
				найдена.
			</div>
		</c:if>

		<c:if test="${not empty news}">
			<!-- Заголовок новости -->
			<h1 class="news-title">
				<i class="bi bi-newspaper me-2"></i>${news.title}
			</h1>

			<!-- Карточка новости -->
			<div class="news-card">
				<!-- Изображение -->


				<!-- Контент -->
				<div class="card-body p-4 p-lg-5">

					<c:if test="${not empty news.authorsText}">
						<div class="mb-3">
							<i class="bi bi-person me-1"></i>Автор(ы): ${news.authorsText}
						</div>
					</c:if>

					<div class="content-text">
						<p class="card-text">${news.content}</p>
					</div>

					<div class="mt-4 d-flex flex-wrap gap-2">
						<a href="javascript:history.back()"
							class="btn btn-secondary btn-sm"> <i
							class="bi bi-arrow-left me-1"></i>Вернуться назад
						</a>

						<c:if
							test="${not empty sessionScope.auth && (sessionScope.auth.roleId == 1 || sessionScope.auth.roleId == 2)}">
							<a
								href="NewsPortalController?command=page_edit_news&id=${news.id}"
								class="btn btn-warning btn-sm"> <i class="bi bi-pencil me-1"></i>Редактировать
							</a>
							<a
								href="NewsPortalController?command=do_delete_news&id=${news.id}"
								class="btn btn-danger btn-sm"
								onclick="return confirm('Вы действительно хотите удалить эту новость?');">
								<i class="bi bi-trash me-1"></i>Удалить
							</a>
						</c:if>

						<a href="NewsPortalController?command=page_news_list"
							class="btn btn-outline-emerald btn-sm"> <i
							class="bi bi-list-ul me-1"></i>Все новости
						</a>
					</div>

					<div class="news-footer">
						<span> <i class="bi bi-calendar3 me-1"></i>Опубликовано: <c:choose>
								<c:when
									test="${not empty news.publishDate and news.publishDate != '0' and news.publishDate != 'null'}">
									<fmt:parseDate value="${news.publishDate}" pattern="yyyy-MM-dd"
										var="parsedDate" />
									<fmt:formatDate value="${parsedDate}" pattern="dd MMMM yyyy" />
								</c:when>
								<c:otherwise>
                                    дата не указана
                                </c:otherwise>
							</c:choose>
						</span>
						<c:if test="${not empty author}">
							<span> <i class="bi bi-person me-1"></i>Опубликовал:
								${author.name} ${author.surname}
							</span>
						</c:if>
					</div>
				</div>
			</div>
		</c:if>

		<c:if test="${empty news && param.notFound != 'true'}">
			<div class="text-center py-5">
				<i class="bi bi-file-earmark-x"
					style="font-size: 4rem; color: var(--text-muted);"></i>
				<p class="text-muted mt-3">Новость не найдена</p>
				<a href="NewsPortalController?command=page_news_list"
					class="btn btn-emerald mt-3"> <i class="bi bi-arrow-left me-1"></i>Вернуться
					к новостям
				</a>
			</div>
		</c:if>
	</main>

	<footer>
		<div class="container">
			<div class="footer-text">
				<p class="mb-1">&copy; 2026 BEAUTY. Все права защищены.</p>
				<p class="small opacity-75 mb-0">Премиальный новостной портал о
					красоте, моде и стиле</p>
			</div>
		</div>
	</footer>

	<!-- Bootstrap JS -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>