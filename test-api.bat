@echo off
REM Script de testes manuais da API para Windows
REM Requisitos: curl instalado (Windows 10+)

setlocal enabledelayedexpansion

set "BASE_URL=http://localhost:8080/api"

echo 🧪 URL Shortener API - Manual Tests
echo.

echo 1️⃣ Health Check
echo GET %BASE_URL%/v1/health
curl -s "%BASE_URL%/v1/health"
echo.
echo.

echo 2️⃣ Shorten a URL
set "TEST_URL=https://developer.mozilla.org/en-US/docs/Web/HTTP/Status/301"
echo POST %BASE_URL%/v1/shorten
echo Body: {"originalUrl": "%TEST_URL%"}
echo.

for /f "delims=" %%i in ('curl -s -X POST "%BASE_URL%/v1/shorten" ^
  -H "Content-Type: application/json" ^
  -d "{\"originalUrl\": \"%TEST_URL%\"}"') do set "RESPONSE=%%i"

echo %RESPONSE%
echo.

echo ✅ Manual tests completed!
pause
