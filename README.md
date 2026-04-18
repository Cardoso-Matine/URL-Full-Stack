# URL Shortener - MVP Fullstack

## 📋 Projeto Completo de Encurtador de URLs

Um aplicativo fullstack moderno para encurtar URLs com interface responsiva e infraestrutura containerizada.

### ✨ Características

- ✅ **Backend REST API** com Java + Spring Boot
- ✅ **Frontend Responsivo** com React + Vite
- ✅ **Banco de Dados** MySQL com validação
- ✅ **Docker Containerizado** com imagens otimizadas (Alpine)
- ✅ **Docker Compose** para orquestração simplificada
- ✅ **CORS Habilitado** para comunicação frontend-backend
- ✅ **Validação de URLs** na API
- ✅ **Contador de Acessos** para cada URL encurtada

### 🏗️ Estrutura do Projeto

```
URL/
├── backend/                          # API REST Spring Boot
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/urlshortener/
│   │   │   │       ├── UrlShortenerApplication.java
│   │   │   │       ├── controller/
│   │   │   │       │   └── UrlController.java
│   │   │   │       ├── service/
│   │   │   │       │   └── UrlShorteningService.java
│   │   │   │       ├── repository/
│   │   │   │       │   └── UrlMappingRepository.java
│   │   │   │       ├── model/
│   │   │   │       │   └── UrlMapping.java
│   │   │   │       └── dto/
│   │   │   │           ├── UrlRequest.java
│   │   │   │           └── UrlResponse.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   ├── pom.xml
│   └── .gitignore
│
├── frontend/                         # App React + Vite
│   ├── src/
│   │   ├── components/
│   │   │   ├── UrlForm.jsx
│   │   │   ├── UrlForm.css
│   │   │   ├── UrlResult.jsx
│   │   │   └── UrlResult.css
│   │   ├── App.jsx
│   │   ├── App.css
│   │   ├── main.jsx
│   │   └── index.css
│   ├── index.html
│   ├── package.json
│   ├── vite.config.js
│   ├── .gitignore
│   └── dist/                        # Build output (gerado)
│
├── docker-compose.yml               # Orquestração de containers
├── Dockerfile.backend               # Build backend otimizado
├── Dockerfile.frontend              # Build frontend otimizado
└── README.md                         # Este arquivo

```

### 🚀 Começando Rapidamente

#### Pré-requisitos
- Docker e Docker Compose instalados
- Git (opcional)

#### Instalação e Execução

1. **Clone ou navegue até o diretório do projeto:**
   ```bash
   cd e:\Carson\Engenharia\Estudos\PROJETOS\URL
   ```

2. **Inicie os containers com Docker Compose:**
   ```bash
   docker-compose up -d
   ```

3. **Aguarde a inicialização** (primeiro build pode levar alguns minutos):
   ```bash
   docker-compose logs -f
   ```

4. **Acesse a aplicação:**
   - **Frontend:** http://localhost:5173
   - **Backend API:** http://localhost:8080/api
   - **Health Check:** http://localhost:8080/api/v1/health

### 🛠️ Desenvolvimento Local (sem Docker)

#### Backend

1. **Requisitos:** Java 17+, Maven
2. **Inicie o MySQL:**
   ```bash
   docker run -d -p 3306:3306 \
     -e MYSQL_ROOT_PASSWORD=root123 \
     -e MYSQL_DATABASE=urlshortener \
     mysql:8.0-alpine
   ```

3. **Execute o backend:**
   ```bash
   cd backend
   mvn clean install
   mvn spring-boot:run
   ```

4. **API disponível em:** http://localhost:8080/api

#### Frontend

1. **Requisitos:** Node.js 18+
2. **Instale as dependências e execute:**
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

3. **App disponível em:** http://localhost:5173

### 📡 API Endpoints

#### 1. Encurtar URL
```http
POST /api/v1/shorten
Content-Type: application/json

{
  "originalUrl": "https://example.com/very/long/url/path"
}
```

**Response (201 Created):**
```json
{
  "shortCode": "abc123",
  "shortUrl": "http://localhost:8080/api/shorten/abc123",
  "originalUrl": "https://example.com/very/long/url/path",
  "accessCount": 0
}
```

#### 2. Redirecionar para URL Original
```http
GET /api/v1/shorten/{shortCode}
```

**Response (301 Moved Permanently):**
- Redireciona para a URL original
- Incrementa contador de acessos automaticamente

#### 3. Health Check
```http
GET /api/v1/health
```

**Response (200):**
```json
"URL Shortener API is running"
```

### 🗄️ Schema do Banco de Dados

**Tabela: url_mappings**
```sql
CREATE TABLE url_mappings (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  short_code VARCHAR(10) UNIQUE NOT NULL,
  original_url LONGTEXT NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  access_count BIGINT DEFAULT 0
);
```

### 🎨 Interface do Usuário

- **Design Responsivo:** Funciona em desktop, tablet e mobile
- **Gradiente Moderno:** Interface visual atraente
- **Feedback Instantâneo:** Mensagens de erro e sucesso em tempo real
- **Botão Copy:** Copia o URL encurtado para a área de transferência
- **Contador:** Mostra quantas vezes a URL foi acessada

### 🐳 Docker

#### Imagens Utilizadas
- **Backend:** `eclipse-temurin:17-jre-alpine` (~200MB)
- **Frontend:** `node:18-alpine` (runtime) (~150MB)
- **Database:** `mysql:8.0-alpine` (~200MB)

#### Multi-stage Builds
- Reduzem tamanho final das imagens
- Backend: builder stage + runtime stage
- Frontend: builder stage + serve stage

#### Gerenciar Containers

```bash
# Ver status
docker-compose ps

# Logs
docker-compose logs -f backend
docker-compose logs -f frontend
docker-compose logs -f mysql

# Parar
docker-compose down

# Remover volumes (limpa dados)
docker-compose down -v

# Rebuild
docker-compose build --no-cache
docker-compose up -d
```

### 📊 Tecnologias Stack

**Backend:**
- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL 8.0
- Lombok
- Commons Lang3

**Frontend:**
- React 18.2
- Vite 5.0
- Axios (HTTP Client)
- CSS3 com Gradientes

**Infra:**
- Docker & Docker Compose
- Alpine Linux (imagens otimizadas)

### 🔒 Validações

- **URL:** Validação de formato com regex no backend
- **Duplicatas:** URLs já encurtadas são reutilizadas
- **Segurança:** CORS habilitado, validação de entrada
- **Tratamento de Erros:** Mensagens claras em caso de falhas

### 📈 Casos de Uso

1. **Compartilhamento em Redes Sociais:** URLs curtas são mais fáceis de copiar
2. **Rastreamento:** Contador de acessos para análise
3. **URLs Dinâmicas:** Gera um código único para cada URL longa
4. **Redirects:** Sistema simples de redirecionamento 301

### 🚀 Deploy em Produção

Para deployer em ambiente de produção:

1. **Usar domínio próprio** ao invés de localhost
2. **Configurar HTTPS** com certificados SSL
3. **Aumentar tamanho do short code** para evitar colisões
4. **Adicionar autenticação** para URLs privadas (opcional)
5. **Usar reverse proxy** (Nginx/Apache)
6. **Implementar rate limiting** na API
7. **Configurar backups** automáticos do MySQL

### 📝 Variáveis de Ambiente

**Backend (.env):**
```
SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/urlshortener
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=root123
SERVER_PORT=8080
```

**Frontend (.env):**
```
VITE_API_URL=http://localhost:8080/api
```

### 🐛 Troubleshooting

**Erro: "Connection refused" ao conectar backend com MySQL**
- Aguarde a inicialização do MySQL (health check)
- Verifique em `docker-compose logs mysql`

**Erro: "Port already in use"**
- Mude as portas em `docker-compose.yml`
- Ou finalize containers existentes: `docker-compose down`

**Frontend não consegue conectar à API**
- Verifique `VITE_API_URL` em ambiente
- Confirme que o backend está rodando: `docker-compose logs backend`

### 📄 Licença

Este projeto é um MVP e pode ser usado e modificado livremente.

---

**Desenvolvido com ❤️ | URL Shortener MVP 2024**
