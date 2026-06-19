# Gerenciamento de Estoque — Full-Stack

Sistema de gerenciamento de estoque com Spring Boot 3.5 + Angular 17 + PrimeNG + MySQL 8.

---

## Pré-requisitos

| Ferramenta | Versão mínima |
|---|---|
| Java (JDK) | 21 |
| Maven | 3.9+ (ou usar `mvnw`) |
| Node.js | 18+ |
| npm | 9+ |
| Docker + Docker Compose | Docker Desktop ou Engine |

---

## Estrutura do Projeto

```
gerenciamento-estoque/
├── estoque-api/          ← Backend Spring Boot
├── estoque-frontend/     ← Frontend Angular
└── README.md
```

---

## Como Executar

### Opção A — Docker completo (tudo de uma vez).

Sobe banco, backend e frontend em containers:

```bash
docker compose up --build
```

| Serviço | URL |
|---|---|
| Frontend | http://localhost |
| API | http://localhost:8080 |
| Swagger UI | http://localhost:8080/swagger-ui.html |

> No modo Docker o frontend usa nginx como proxy reverso para `/api`, sem depender da porta 8080 diretamente.

Para parar e remover os containers:
```bash
docker compose down
```

---

### Opção B — Desenvolvimento local (recomendado para dev)

#### 1. Banco de Dados (Docker)

```bash
cd estoque-api/estoque-api
docker compose up -d
```

Sobe apenas o MySQL 8 na porta **3306** com:
- Database: `estoque_db`  
- User: `estoque` / Password: `estoque123`

#### 2. Backend (Spring Boot)

```bash
cd estoque-api/estoque-api
./mvnw spring-boot:run
```

> **Windows:** `mvnw.cmd spring-boot:run`

O Flyway aplica automaticamente as migrations ao subir. A API estará em `http://localhost:8080`.

**Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

#### 3. Frontend (Angular)

```bash
cd estoque-frontend
npm install
npm start
```

A aplicação estará em [http://localhost:4200](http://localhost:4200).

---

## Executar Testes (Backend)

Os testes de integração usam **Testcontainers**, que sobe automaticamente um MySQL via Docker:

```bash
cd estoque-api/estoque-api
./mvnw test
```

---

## API Endpoints

### Categorias — `GET /api/categorias`
| Método | Rota | Descrição |
|---|---|---|
| GET | `/api/categorias` | Listar categorias paginado |
| GET | `/api/categorias/ativas` | Listar apenas ativas (para selects) |
| GET | `/api/categorias/{id}` | Buscar por ID |
| POST | `/api/categorias` | Criar |
| PUT | `/api/categorias/{id}` | Atualizar |
| DELETE | `/api/categorias/{id}` | Desativar (soft-delete) |

### Produtos — `GET /api/produtos`
| Método | Rota | Params | Descrição |
|---|---|---|---|
| GET | `/api/produtos` | `nome`, `categoriaId`, `ativo`, `page`, `size`, `sort` | Listar com filtros e paginação |
| GET | `/api/produtos/{id}` | — | Buscar por ID |
| POST | `/api/produtos` | — | Criar |
| PUT | `/api/produtos/{id}` | — | Atualizar |
| DELETE | `/api/produtos/{id}` | — | Desativar (soft-delete) |
| POST | `/api/produtos/{id}/movimentacoes` | — | Registrar movimentação de estoque |
| GET | `/api/produtos/{id}/movimentacoes` | `page`, `size` | Listar movimentações |

---

## Decisões e Trade-offs

### Exclusão de Categorias (soft-delete)
Categorias são **desativadas** (`ativo=false`) ao invés de excluídas fisicamente, pelo mesmo motivo dos produtos: preservar o histórico de movimentações associadas. O endpoint `GET /api/categorias/ativas` retorna apenas as ativas para uso em selects do frontend.

### Exclusão de Produtos (soft-delete)
Produtos são **desativados** ao invés de excluídos fisicamente, pois preservar o histórico de movimentações é essencial para auditoria. O campo `ativo=false` mantém o histórico.

### Controle de Concorrência (Optimistic Locking)
A entidade `Produto` usa `@Version` (campo `versao`). Em caso de duas requisições concorrentes de movimentação, a segunda retorna **409 Conflict** informando ao cliente para tentar novamente.

### Filtros com JPA Specifications
O filtro de produtos usa `JpaSpecificationExecutor` com `Specification<Produto>`, evitando queries nativas e mantendo a tipagem segura. O `@EntityGraph` garante que a categoria seja carregada em um único JOIN, prevenindo o problema N+1.

### Formato de Erros (RFC 7807 ProblemDetail)
Todos os erros seguem o padrão `ProblemDetail` (RFC 7807) do Spring 6, com campos `title`, `detail` e extensões como `campos` para erros de validação.

---

## Tecnologias Utilizadas

**Backend:**
- Java 21 (Records, Text Blocks)
- Spring Boot 3.5
- Spring Data JPA + Specifications
- Flyway para migrações
- Bean Validation (Jakarta)
- SpringDoc OpenAPI 2.6 (Swagger UI)
- Testcontainers + JUnit 5
- MySQL 8 / Docker

**Frontend:**
- Angular 17 (Standalone Components)
- PrimeNG 17 (p-table, p-dialog, p-dropdown, p-confirmDialog, p-toast, p-selectButton)
- PrimeFlex (utilitários CSS)
- Reactive Forms
- HttpInterceptor funcional para tratamento centralizado de erros
- Environments para configuração da URL da API
