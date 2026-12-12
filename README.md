# API de Cadastro de Produtos

Transforme os dados de uma pequena papelaria em um catálogo que continuará disponível depois que o servidor reinicia. Você vai cadastrar um produto por HTTP e conferir o registro em uma lista.

## Cliente
O cliente envia dados no formato JSON.

## Servidor
O servidor é baseado em Spring MVC, que valida os campos recebidos.

## Banco de Dados
Os dados são armazenados localmente em um arquivo H2.

## Contrato do Catálogo

### POST /produtos
Recebe o nome e o preço em centavos e devolve o produto com um UUID.

**Exemplo de Request:**
```json
{
  "nome": "Caderno",
  "preco": 1290
}
```

**Exemplo de Response:**
```json
{
  "id": "123e4567-e89b-12d3-a456-426614174000",
  "nome": "Caderno",
  "preco": 1290
}
```

### GET /produtos
Lista o catálogo por nome. Um caderno de R$ 12,90 entra como 1290, sem arredondamento decimal.

**Exemplo de Response:**
```json
[
  {
    "id": "123e4567-e89b-12d3-a456-426614174000",
    "nome": "Caderno",
    "preco": 1290
  },
  {
    "id": "456e4567-e89b-12d3-a456-426614174000",
    "nome": "Lápis",
    "preco": 50
  }
]
```