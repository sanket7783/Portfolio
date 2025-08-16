@echo off
echo 🚀 Starting Sanket Hambir Portfolio Website...

echo 📦 Installing frontend dependencies...
cd frontend
call npm install
cd ..

echo 🔨 Building backend...
cd backend
call mvn clean compile
cd ..

echo ✅ Setup completed!
echo.
echo 🎯 Starting services...
echo.

echo 🌐 Starting Backend (Spring Boot)...
start "Backend" cmd /k "cd backend && mvn spring-boot:run"

echo ⏳ Waiting for backend to start...
timeout /t 10 /nobreak >nul

echo 🎨 Starting Frontend (React)...
start "Frontend" cmd /k "cd frontend && npm start"

echo.
echo 🎉 Services are starting!
echo 🌐 Frontend: http://localhost:3000
echo 🔧 Backend API: http://localhost:8080
echo 📊 H2 Database: http://localhost:8080/h2-console
echo.
echo Press any key to exit this window...
pause >nul 