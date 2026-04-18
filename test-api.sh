#!/bin/bash

# Script de testes manuais da API
# Requisitos: curl instalado

BASE_URL="http://localhost:8080/api"

echo "🧪 URL Shortener API - Manual Tests"
echo ""

# Test 1: Health Check
echo "1️⃣ Health Check"
echo "GET $BASE_URL/v1/health"
curl -s "$BASE_URL/v1/health"
echo ""
echo ""

# Test 2: Shorten a URL
TEST_URL="https://developer.mozilla.org/en-US/docs/Web/HTTP/Status/301"
echo "2️⃣ Shorten a URL"
echo "POST $BASE_URL/v1/shorten"
echo "Body: {\"originalUrl\": \"$TEST_URL\"}"
echo ""
RESPONSE=$(curl -s -X POST "$BASE_URL/v1/shorten" \
  -H "Content-Type: application/json" \
  -d "{\"originalUrl\": \"$TEST_URL\"}")
echo "$RESPONSE" | jq '.'
echo ""

# Extract short code from response
SHORT_CODE=$(echo "$RESPONSE" | jq -r '.shortCode // empty')

if [ ! -z "$SHORT_CODE" ]; then
    echo "3️⃣ Redirect to Original URL (should follow redirect)"
    echo "GET $BASE_URL/v1/shorten/$SHORT_CODE"
    echo ""
    curl -s -L -i "$BASE_URL/v1/shorten/$SHORT_CODE" | head -15
    echo ""
    echo ""
fi

echo "✅ Manual tests completed!"
