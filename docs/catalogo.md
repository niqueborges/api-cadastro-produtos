# Projeto 001 — API de Cadastro de Produtos (`catalogo`)

API REST simples para cadastro e listagem de produtos de uma papelaria, com persistência local em arquivo H2.

## Stack

- Java 17+ / Maven
- Spring Boot (Spring Web, JDBC API, Validation)
- H2 Database (arquivo local `./catalogo-local`)
- Python 3 (script `verificar.py` para testes automáticos)

## Estrutura principal

- `src/main/java/br/modus/App.java` — classe principal (`@SpringBootApplication`)
- `src/main/java/br/modus/Produtos.java` — controller REST (`/produtos`)
- `src/main/resources/application.properties` — configuração do servidor (`127.0.0.1:8080`) e datasource H2
- `src/main/resources/schema.sql` — criação da tabela `produto`

## Contrato HTTP

### `POST /produtos`

Cadastra um produto recebendo `nome` (não vazio, até 80 caracteres) e `centavos` (inteiro positivo).

**Request:**
```json
{
  "nome": "Caderno",
  "preco": 1290
}
```
*(Campo no código atual: `"centavos"`)*

**Response (`201 Created`):**
```json
{
  "id": "123e4567-e89b-12d3-a456-426614174000",
  "nome": "Caderno",
  "centavos": 1290
}
```

### `GET /produtos`

Lista os produtos cadastrados ordenados por `nome` e `id`.

## Como executar

Dentro da pasta `catalogo/`:

```bash
mvn spring-boot:run
```

## Como testar

Com a aplicação rodando na porta `8080`, em outro terminal dentro de `catalogo/`:

```bash
url=http://127.0.0.1:8080/produtos

# Cadastrar produto
curl -i "$url" -H 'Content-Type: application/json' \
  -d '{"nome":"Caderno","centavos":1290}'

# Listar produtos
curl -s "$url"

# Cenário inválido (esperado: 400 Bad Request)
curl -i "$url" -H 'Content-Type: application/json' \
  -d '{"nome":" ","centavos":1290}'
```

Ou execute a verificação automática:

```bash
python3 verificar.py
```
