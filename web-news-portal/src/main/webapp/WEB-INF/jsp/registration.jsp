<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Регистрация — BEAUTY</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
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
}

.navbar-brand {
	font-weight: 800;
	font-size: 1.6rem;
	color: var(--emerald) !important;
}

.navbar-dark .navbar-nav .nav-link {
	color: var(--text-main);
	font-weight: 500;
}

.navbar-dark .navbar-nav .nav-link:hover {
	color: var(--emerald-accent);
}

.navbar-dark.bg-transparent {
	background-color: rgba(255, 255, 255, 0.95) !important;
	backdrop-filter: blur(10px);
	border-bottom: 1px solid rgba(15, 92, 85, 0.1);
}

.registration-card {
	border: none;
	border-radius: 18px;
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

.btn-register {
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

.btn-register:hover {
	background-color: var(--emerald);
	border-color: var(--emerald);
}

.text-muted a {
	color: var(--emerald-accent) !important;
	text-decoration: none;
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
}

.language-selector {
	min-width: 120px;
	border: 1px solid var(--emerald-light);
	color: var(--text-main);
	background-color: white;
}

.password-requirements {
	font-size: 0.85rem;
	color: var(--text-muted);
	margin-bottom: 1rem;
}

.alert {
	border-radius: 12px;
	margin-bottom: 1.5rem;
}
</style>
</head>
<body>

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
						<li class="nav-item"><a class="nav-link"
							href="NewsPortalController?command=page_auth">Вход</a></li>
						<li class="nav-item"><a class="nav-link active"
							href="NewsPortalController?command=page_registration">Регистрация</a></li>
					</ul>
					<div class="d-flex align-items-center">
						
						<a href="NewsPortalController?command=page_main"
							class="btn btn-sm btn-outline-secondary">← На главную</a>
					</div>
				</div>
			</div>
		</nav>
	</header>

	<main
		class="container d-flex align-items-center justify-content-center flex-grow-1 py-5">
		<div class="text-center">
			<h2 class="section-title">Создать аккаунт</h2>
			<div class="registration-card">

				<!-- Сообщения об ошибках -->
				<c:if test="${param.registerError eq 'true'}">
					<div class="alert alert-danger">
						<i class="bi bi-exclamation-triangle-fill me-2"></i>
						Ошибка регистрации. Проверьте корректность введённых данных.
					</div>
				</c:if>
				
				<c:if test="${param.email_exists eq 'true'}">
					<div class="alert alert-warning">
						<i class="bi bi-envelope-exclamation me-2"></i>
						Пользователь с таким email уже существует.
					</div>
				</c:if>
				
				<c:if test="${param.invalid_data eq 'true'}">
					<div class="alert alert-danger">
						<i class="bi bi-x-circle-fill me-2"></i>
						Неверный формат данных. Email должен быть корректным, пароль - не менее 6 символов.
					</div>
				</c:if>

				<form action="NewsPortalController" method="POST">
					<input type="hidden" name="command" value="do_registration" />
					
					<div class="mb-3">
						<input type="email" name="email" class="form-control"
							placeholder="Email (логин)" required 
							value="<c:out value='${param.email}'/>">
					</div>
					
					<div class="mb-3">
						<input type="text" name="name" class="form-control"
							placeholder="Имя" required 
							value="<c:out value='${param.name}'/>">
					</div>
					
					<div class="mb-3">
						<input type="text" name="surname" class="form-control"
							placeholder="Фамилия" required 
							value="<c:out value='${param.surname}'/>">
					</div>
					
					<div class="mb-4">
						<input type="password" name="password" class="form-control"
							placeholder="Пароль" required>
					</div>
					
					<div class="password-requirements">
						<small>Пароль должен содержать минимум 6 символов (латиница, цифры, спецсимволы)</small>
					</div>
					
					<button type="submit" class="btn btn-register mt-3">Зарегистрироваться</button>
				</form>
				
				<div class="mt-4 text-muted">
					<p class="mb-1">
						Уже есть аккаунт? <a href="NewsPortalController?command=page_auth">Войдите</a>
					</p>
					<p class="mb-0">
						Или <a href="NewsPortalController?command=page_main">вернитесь на главную</a>
					</p>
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

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>