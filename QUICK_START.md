# 🚀 Guia de Início Rápido

## Requisitos Mínimos

- **Docker** e **Docker Compose**
- Porta `5173` (Frontend) disponível
- Porta `8080` (Backend) disponível
- Porta `3306` (MySQL) disponível

## ⚡ Iniciar em 30 Segundos

### Windows (PowerShell)
```powershell
cd e:\Carson\Engenharia\Estudos\PROJETOS\URL
.\start.bat
```

### macOS / Linux (Bash)
```bash
cd e/Carson/Engenharia/Estudos/PROJETOS/URL
chmod +x start.sh
./start.sh
```

### Manual
```bash
docker-compose up -d
```

## 🌐 Acessar a Aplicação

Após iniciar (aguarde ~10-15 segundos no primeiro boot):

| Serviço | URL | Descrição |
|---------|-----|-----------|
| **Frontend** | http://localhost:5173 | Interface da aplicação |
| **Backend API** | http://localhost:8080/api | Endpoints REST |
| **Health Check** | http://localhost:8080/api/v1/health | Validar backend |
| **MySQL** | localhost:3306 | Banco de dados |

## 📝 Primeiro Teste

### Via Interface Web
1. Abra http://localhost:5173
2. Cole uma URL longa: `https://www.google.com/search?q=url+shortener`
3. Clique em "Shorten URL"
4. Copie o código curto gerado

### Via cURL (Terminal)
```bash
# Encurtar URL
curl -X POST http://localhost:8080/api/v1/shorten \
  -H "Content-Type: application/json" \
  -d '{"originalUrl":"https://example.com/long/path"}'

# Redirecionar (substitua ABC123 pelo código retornado)
curl -L http://localhost:8080/api/v1/shorten/ABC123
```

## 📊 Visualizar Logs

```bash
# Ver todos os logs
docker-compose logs -f

# Apenas backend
docker-compose logs -f backend

# Apenas frontend
docker-compose logs -f frontend

# Apenas banco de dados
docker-compose logs -f mysql
```

## 🛑 Parar a Aplicação

```bash
# Parar mas manter dados
docker-compose stop

# Parar e remover containers (dados persistem em volumes)
docker-compose down

# Parar e remover TUDO (incluindo dados)
docker-compose down -v
```

## 🔄 Rebuild Após Alterações

### Backend (Java)
```bash
# Rebuild automático (Docker Compose detecta mudanças em pom.xml)
docker-compose rebuild backend
docker-compose up -d backend
```

### Frontend (React)
```bash
# Rebuild automático (Vite hot reload)
docker-compose rebuild frontend
docker-compose up -d frontend
```

## 📁 Estrutura de Pastas

```
URL/
├── backend/              → API Spring Boot (Java)
├── frontend/             → App React + Vite
├── docker-compose.yml    → Orquestração
├── Dockerfile.*          → Configurações Docker
├── README.md             → Documentação completa
├── QUICK_START.md        → Este arquivo
├── start.sh / start.bat  → Scripts de inicialização
└── test-api.sh / test-api.bat → Scripts de teste
```

## ⚠️ Troubleshooting

### Erro: "Port already in use"
```bash
# Altere as portas em docker-compose.yml ou encerre os containers
docker ps
docker stop <container_id>
```

### Erro: "Connection refused" (Frontend → Backend)
```bash
# Aguarde a inicialização completa (pode levar 20-30s no primeiro boot)
docker-compose logs mysql  # Confirm MySQL está pronto
docker-compose logs backend  # Confirm backend iniciou
```

### Banco de dados vazio
```bash
# Limpe os volumes e reinicie
docker-compose down -v
docker-compose up -d
```

### Frontend não atualiza após mudanças
```bash
# Rebuild e restart
docker-compose build frontend --no-cache
docker-compose up -d frontend
```

## 🎯 Próximos Passos

1. **Adicionar autenticação** → JWT tokens no backend
2. **Analytics** → Dashboard de estatísticas
3. **Custom domains** → URLs personalizadas
4. **QR Codes** → Gerar QR para cada URL encurtada
5. **API Keys** → Rate limiting e uso privado
6. **S3/CDN** → Otimizar distribuição de conteúdo

## 📞 Suporte

Para dúvidas ou problemas:
1. Verifique [README.md](README.md) para documentação completa
2. Revise logs: `docker-compose logs`
3. Valide conectividade: `docker-compose ps`

---

**Desenvolvido com ❤️ | URL Shortener MVP 2024**
