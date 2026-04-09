<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ошибка - BEAUTY</title>
    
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
            --error-red: #e74c3c;
        }

        body {
            background: linear-gradient(135deg, var(--bg-light) 0%, #ffffff 100%);
            font-family: 'Segoe UI', system-ui, sans-serif;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
        }
        
        /* Навбар в стиле портала */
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

        .navbar-dark .navbar-nav .nav-link:hover {
            color: var(--emerald-accent);
        }

        .navbar-dark.bg-transparent {
            background-color: rgba(255, 255, 255, 0.95) !important;
            backdrop-filter: blur(10px);
            border-bottom: 1px solid rgba(15, 92, 85, 0.1);
            box-shadow: 0 2px 10px rgba(0,0,0,0.03);
        }
        
        /* Карточка ошибки */
        .error-box {
            max-width: 500px;
            margin: 60px auto;
            background: white;
            padding: 40px 30px;
            border-radius: 24px;
            box-shadow: var(--card-shadow);
            text-align: center;
            transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
        }
        
        .error-box:hover {
            transform: translateY(-8px);
            box-shadow: 0 15px 35px rgba(15, 92, 85, 0.12);
        }
        
        /* Смайлик в стиле сайта */
        .error-icon {
            width: 140px;
            height: 140px;
            margin: 0 auto 15px;
            background: linear-gradient(135deg, var(--emerald-accent) 0%, var(--emerald) 100%);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            animation: float 3s ease-in-out infinite;
            box-shadow: 0 10px 25px rgba(26, 188, 156, 0.3);
        }
        
        .error-icon i {
            font-size: 70px;
            color: white;
            filter: drop-shadow(0 2px 5px rgba(0,0,0,0.2));
        }
        
        /* Анимация плавания */
        @keyframes float {
            0%, 100% {
                transform: translateY(0);
            }
            50% {
                transform: translateY(-8px);
            }
        }
        
        /* Красная цифра 500 */
        .error-code {
            font-size: 72px;
            font-weight: 800;
            color: var(--error-red);
            margin-top: -15px;
            margin-bottom: 15px;
            letter-spacing: -2px;
            animation: pulseGlow 2s ease-in-out infinite;
        }
        
        @keyframes pulseGlow {
            0%, 100% {
                text-shadow: 0 0 5px rgba(231, 76, 60, 0.3);
            }
            50% {
                text-shadow: 0 0 20px rgba(231, 76, 60, 0.6);
            }
        }
        
        .error-title {
            font-size: 24px;
            font-weight: 700;
            color: var(--emerald);
            margin-bottom: 15px;
            position: relative;
            display: inline-block;
        }
        
        .error-title::after {
            content: '';
            display: block;
            width: 60px;
            height: 3px;
            background: var(--emerald-accent);
            margin: 12px auto 0;
            border-radius: 3px;
        }
        
        .error-message {
            color: var(--text-muted);
            margin-bottom: 35px;
            font-size: 14px;
            line-height: 1.6;
        }
        
        /* Кнопки зеленого цвета одинаковой ширины */
        .button-group {
            display: flex;
            gap: 15px;
            justify-content: center;
        }
        
        .btn-home {
            background-color: var(--emerald-accent);
            color: white;
            border: none;
            padding: 12px 0;
            border-radius: 40px;
            text-decoration: none;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            gap: 8px;
            font-weight: 600;
            transition: all 0.3s ease;
            width: 160px;
            box-shadow: 0 4px 10px rgba(26, 188, 156, 0.3);
        }
        
        .btn-home:hover {
            background-color: var(--emerald);
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(26, 188, 156, 0.4);
            color: white;
        }
        
        .btn-back {
            background-color: var(--emerald-accent);
            color: white;
            border: none;
            padding: 12px 0;
            border-radius: 40px;
            text-decoration: none;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            gap: 8px;
            font-weight: 600;
            transition: all 0.3s ease;
            width: 160px;
            box-shadow: 0 4px 10px rgba(26, 188, 156, 0.3);
        }
        
        .btn-back:hover {
            background-color: var(--emerald);
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(26, 188, 156, 0.4);
            color: white;
        }
        
        /* Футер в стиле портала */
        footer {
            background: var(--emerald);
            color: white;
            padding: 2rem 0;
            margin-top: auto;
            font-size: 0.9rem;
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
            font-size: 0.875rem;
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
            font-size: 0.875rem;
        }
        
        .btn-register:hover {
            background-color: var(--emerald);
            border-color: var(--emerald);
        }
        
        @media (max-width: 576px) {
            .error-box {
                margin: 40px 20px;
                padding: 30px 20px;
            }
            
            .error-icon {
                width: 110px;
                height: 110px;
            }
            
            .error-icon i {
                font-size: 55px;
            }
            
            .error-code {
                font-size: 54px;
                margin-top: -10px;
            }
            
            .error-title {
                font-size: 20px;
            }
            
            .btn-home, .btn-back {
                width: 140px;
                padding: 10px 0;
                font-size: 14px;
            }
            
            .button-group {
                gap: 10px;
            }
        }
    </style>
</head>
<body>

<!-- Header / Navbar в стиле портала -->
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
                        <a class="nav-link" href="NewsPortalController?command=page_main">Главная</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="NewsPortalController?command=page_news_list">Новости</a>
                    </li>
                </ul>
                <div class="d-flex align-items-center">
                
                    <a href="NewsPortalController?command=page_auth" class="btn btn-login btn-sm me-2">Войти</a>
                    <a href="NewsPortalController?command=page_registration" class="btn btn-register btn-sm">Регистрация</a>
                </div>
            </div>
        </div>
    </nav>
</header>

<!-- Блок ошибки -->
<div class="error-box">
    
    <!-- Зеленый смайлик в стиле сайта -->
    <div class="error-icon">
        <i class="bi bi-emoji-frown"></i>
    </div>
    
    <!-- Красная цифра 500 -->
    <div class="error-code">
        <c:choose>
            <c:when test="${not empty errorCode}">
                ${errorCode}
            </c:when>
            <c:otherwise>
                500
            </c:otherwise>
        </c:choose>
    </div>
    
    <!-- Заголовок ошибки -->
    <div class="error-title">
        <c:choose>
            <c:when test="${errorCode == 404}">
                Страница не найдена
            </c:when>
            <c:when test="${errorCode == 403}">
                Доступ запрещен
            </c:when>
            <c:otherwise>
                Внутренняя ошибка сервера
            </c:otherwise>
        </c:choose>
    </div>
    
    <!-- Сообщение об ошибке -->
    <div class="error-message">
        <c:choose>
            <c:when test="${not empty errorMessage}">
                ${errorMessage}
            </c:when>
            <c:otherwise>
                Извините, на сервере произошла ошибка.<br>
                Наша команда уже работает над её устранением.
            </c:otherwise>
        </c:choose>
    </div>
    
    <!-- Кнопки зеленого цвета одинаковой ширины -->
    <div class="button-group">
        <a href="NewsPortalController?command=page_main" class="btn-home">
            <i class="bi bi-house-door"></i> На главную
        </a>
        <a href="javascript:history.back()" class="btn-back">
            <i class="bi bi-arrow-left"></i> Назад
        </a>
    </div>
</div>

<!-- Footer в стиле портала -->
<footer class="text-center">
    <div class="container">
        <div class="row">
            <div class="col-md-6 mx-auto">
                <p class="mb-2">&copy; 2026 BEAUTY. Все права защищены.</p>
                <p class="small opacity-75 mb-0">
                    <a href="NewsPortalController?command=page_about">О нас</a> | 
                    <a href="NewsPortalController?command=page_contact">Контакты</a> | 
                    <a href="NewsPortalController?command=page_help">Помощь</a>
                </p>
            </div>
        </div>
    </div>
</footer>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>