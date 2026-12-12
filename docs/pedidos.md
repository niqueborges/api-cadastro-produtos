# Projeto 002 — API de Pedidos com Controle de Estoque (`pedidos`)

API REST para criação de pedidos com baixa transacional de estoque em PostgreSQL, garantindo integridade mesmo sob concorrência.

## Stack

- Java 17+ / Maven
- Spring Boot (Spring Web, JDBC API, Validation, Docker Compose Support)
- PostgreSQL (via Docker Compose na porta `55432`)
- Python 3 (script `verificar.py` para testes automáticos)

## Estrutura principal

- `compose.yaml` — serviço `banco` (PostgreSQL com volume `dados:/var/lib/postgresql`)
- `src/main/java/br/modus/App.java` — classe principal (`@SpringBootApplication`)
- `src/main/java/br/modus/Reserva.java` — serviço transacional (`@Transactional`) que valida o SKU, insere o pedido e debita o estoque
- `src/main/java/br/modus/Pedidos.java` — controller REST (`POST /pedidos` e `GET /estoque/{sku}`)
- `src/main/resources/application.properties` — configuração do servidor (`127.0.0.1:8081`) e PostgreSQL
- `src/main/resources/schema.sql` — tabelas `estoque` e `pedido`, com carga inicial (`CADERNO`, saldo `5`)

## Contrato HTTP

- `POST /pedidos` — recebe `sku` e `quantidade` (`> 0`).
  - `201 Created`: pedido confirmado e estoque debitado (retorna `id`).
  - `400 Bad Request`: payload inválido.
  - `404 Not Found`: SKU desconhecido.
  - `409 Conflict`: estoque insuficiente (transação desfaz o `INSERT` do pedido).
- `GET /estoque/{sku}` — retorna `sku`, `saldo` atual e contagem de `pedidos` persistidos (`404` se SKU não existir).

## Como executar

Dentro da pasta `pedidos/`:

```bash
mvn spring-boot:run
```

> O Spring Boot Docker Compose sobe o container PostgreSQL automaticamente ao iniciar a aplicação. Se preferir subir manualmente antes:
> ```bash
> docker compose up -d
> ```

## Como testar

Com a aplicação rodando na porta `8081`, em outro terminal dentro de `pedidos/`:

```bash
base=http://127.0.0.1:8081
saldo() { curl -s "$base/estoque/CADERNO"; echo; }
comprar() {
  curl -i "$base/pedidos" -H 'Content-Type: application/json' \
    -d "{\"sku\":\"CADERNO\",\"quantidade\":$1}"
}

saldo
comprar 2
saldo
comprar 4
saldo
```

Ou execute a verificação automática:

```bash
python3 verificar.py
```
