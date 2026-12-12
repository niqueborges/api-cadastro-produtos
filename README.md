# Oficina de Spring Boot — Projetos

Repositório com os projetos práticos desenvolvidos durante as aulas da **Oficina de Spring Boot (Modus)**. Até o momento, contém dois projetos independentes:

| Projeto | Pasta | Descrição | Porta | Documentação |
| :--- | :--- | :--- | :--- | :--- |
| **001 — Catálogo** | [`catalogo/`](catalogo/) | API de cadastro e listagem de produtos com H2 local | `8080` | [docs/catalogo.md](docs/catalogo.md) |
| **002 — Pedidos** | [`pedidos/`](pedidos/) | API de pedidos com controle de estoque transacional em PostgreSQL | `8081` | [docs/pedidos.md](docs/pedidos.md) |

## Pré-requisitos

- Java 17+
- Maven 3.6.3+
- Docker com Compose v2 (para o projeto `pedidos`)
- Python 3 (para rodar os scripts `verificar.py`)

## Execução rápida

### Catálogo
```bash
cd catalogo
mvn spring-boot:run
```

### Pedidos
```bash
cd pedidos
mvn spring-boot:run
```

Para detalhes de contrato HTTP, banco de dados e testes de cada projeto, consulte os arquivos em [`docs/`](docs/).

## Testes e CI

- **Testes unitários**:
  ```bash
  cd catalogo && ./mvnw test -Dtest=ProdutosTest
  cd pedidos && ./mvnw test -Dtest=ReservaTest
  ```
- **CI (GitHub Actions)**: configurado em [`.github/workflows/ci.yml`](.github/workflows/ci.yml) para rodar os testes unitários em `push` e `pull_request` na `main`.
