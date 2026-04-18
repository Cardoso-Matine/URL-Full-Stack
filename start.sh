#!/bin/bash

# URL Shortener - Quick Start Script
# Este script facilita a inicialização do projeto com Docker

set -e

echo "██╗   ██╗██╗         ███████╗██╗  ██╗ ██████╗ ██████╗ ████████╗███████╗███╗   ██╗███████╗██████╗ "
echo "██║   ██║██║         ██╔════╝██║  ██║██╔═══██╗██╔══██╗╚══██╔══╝██╔════╝████╗  ██║██╔════╝██╔══██╗"
echo "██║   ██║██║         ███████╗███████║██║   ██║██████╔╝   ██║   █████╗  ██╔██╗ ██║█████╗  ██║  ██║"
echo "██║   ██║██║         ╚════██║██╔══██║██║   ██║██╔══██╗   ██║   ██╔══╝  ██║╚██╗██║██╔══╝  ██║  ██║"
echo "╚██████╔╝███████╗    ███████║██║  ██║╚██████╔╝██║  ██║   ██║   ███████╗██║ ╚████║███████╗██████╔╝"
echo " ╚═════╝ ╚══════╝    ╚══════╝╚═╝  ╚═╝ ╚═════╝ ╚═╝  ╚═╝   ╚═╝   ╚══════╝╚═╝  ╚═══╝╚══════╝╚═════╝ "
echo ""
echo "🚀 URL Shortener MVP - Quick Start"
echo ""

# Check if Docker is installed
if ! command -v docker &> /dev/null; then
    echo "❌ Docker is not installed. Please install Docker first."
    exit 1
fi

if ! command -v docker-compose &> /dev/null; then
    echo "❌ Docker Compose is not installed. Please install Docker Compose first."
    exit 1
fi

echo "✅ Docker and Docker Compose are installed"
echo ""

# Start services
echo "🔨 Building and starting containers..."
docker-compose up -d

# Wait for services to be ready
echo ""
echo "⏳ Waiting for services to be ready..."
sleep 10

# Check if services are running
if docker-compose ps | grep -q "Up"; then
    echo "✅ All services are running!"
    echo ""
    echo "📱 Access the application:"
    echo "   - Frontend: http://localhost:5173"
    echo "   - Backend API: http://localhost:8080/api"
    echo "   - Health Check: http://localhost:8080/api/v1/health"
    echo ""
    echo "📊 View logs:"
    echo "   - docker-compose logs -f"
    echo ""
    echo "🛑 To stop all services:"
    echo "   - docker-compose down"
    echo ""
else
    echo "❌ Error starting services. Check logs with:"
    echo "   docker-compose logs"
    exit 1
fi
