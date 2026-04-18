@echo off
REM URL Shortener - Quick Start Script for Windows
REM Este script facilita a inicialização do projeto com Docker

setlocal enabledelayedexpansion

echo.
echo ██╗   ██╗██╗         ███████╗██╗  ██╗ ██████╗ ██████╗ ████████╗███████╗███╗   ██╗███████╗██████╗ 
echo ██║   ██║██║         ██╔════╝██║  ██║██╔═══██╗██╔══██╗╚══██╔══╝██╔════╝████╗  ██║██╔════╝██╔══██╗
echo ██║   ██║██║         ███████╗███████║██║   ██║██████╔╝   ██║   █████╗  ██╔██╗ ██║█████╗  ██║  ██║
echo ██║   ██║██║         ╚════██║██╔══██║██║   ██║██╔══██╗   ██║   ██╔══╝  ██║╚██╗██║██╔══╝  ██║  ██║
echo ╚██████╔╝███████╗    ███████║██║  ██║╚██████╔╝██║  ██║   ██║   ███████╗██║ ╚████║███████╗██████╔╝
echo  ╚═════╝ ╚══════╝    ╚══════╝╚═╝  ╚═╝ ╚═════╝ ╚═╝  ╚═╝   ╚═╝   ╚══════╝╚═╝  ╚═══╝╚══════╝╚═════╝ 
echo.
echo 🚀 URL Shortener MVP - Quick Start
echo.

REM Check if Docker is installed
docker --version >nul 2>&1
if !errorlevel! neq 0 (
    echo ❌ Docker is not installed. Please install Docker Desktop first.
    pause
    exit /b 1
)

docker-compose --version >nul 2>&1
if !errorlevel! neq 0 (
    echo ❌ Docker Compose is not installed. Please install Docker Desktop first.
    pause
    exit /b 1
)

echo ✅ Docker and Docker Compose are installed
echo.

REM Start services
echo 🔨 Building and starting containers...
docker-compose up -d

REM Wait for services
echo.
echo ⏳ Waiting for services to be ready...
timeout /t 10 /nobreak

REM Check status
docker-compose ps | findstr /i "up" >nul
if !errorlevel! equ 0 (
    echo.
    echo ✅ All services are running!
    echo.
    echo 📱 Access the application:
    echo    - Frontend: http://localhost:5173
    echo    - Backend API: http://localhost:8080/api
    echo    - Health Check: http://localhost:8080/api/v1/health
    echo.
    echo 📊 View logs:
    echo    - docker-compose logs -f
    echo.
    echo 🛑 To stop all services:
    echo    - docker-compose down
    echo.
) else (
    echo.
    echo ❌ Error starting services. Check logs with:
    echo    docker-compose logs
    exit /b 1
)

pause
