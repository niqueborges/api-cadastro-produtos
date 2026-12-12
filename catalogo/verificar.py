import json
from urllib.error import HTTPError
from urllib.request import Request, urlopen

def chamar(rota, dados=None):
    corpo = json.dumps(dados).encode() if dados is not None else None
    req = Request("http://127.0.0.1:8080" + rota, data=corpo,
                  headers={"Content-Type": "application/json"})
    try:
        with urlopen(req, timeout=5) as resp:
            return resp.status, json.load(resp)
    except HTTPError as erro:
        return erro.code, None

codigo, lista = chamar("/produtos")
assert codigo == 200
codigo, item = chamar("/produtos", {"nome": " Caderno ", "centavos": 1290})
assert codigo == 201 and item["nome"] == "Caderno" and item["centavos"] == 1290
assert item in chamar("/produtos")[1]
print("OK  cadastro e leitura")

for dados in [{"nome": " ", "centavos": 1290}, {"nome": "Luz", "centavos": 0}]:
    assert chamar("/produtos", dados)[0] == 400
assert len(chamar("/produtos")[1]) == len(lista) + 1
print("OK  nome em branco e valor zero rejeitados sem gravacao")
