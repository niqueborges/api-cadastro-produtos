import json
from urllib.error import HTTPError
from urllib.request import Request, urlopen

def chamar(rota, dados=None):
    corpo = json.dumps(dados).encode() if dados is not None else None
    req = Request("http://127.0.0.1:8081" + rota, data=corpo,
                  headers={"Content-Type": "application/json"})
    try:
        with urlopen(req, timeout=5) as resp:
            return resp.status, json.load(resp)
    except HTTPError as erro:
        return erro.code, None

rota = "/estoque/CADERNO"
codigo, antes = chamar(rota)
assert codigo == 200 and antes["saldo"] >= 1, "Use um banco de treino com saldo."
def pedir(sku, qtd):
    return chamar("/pedidos", {"sku": sku, "quantidade": qtd})

codigo, criado = pedir("CADERNO", 1)
assert codigo == 201 and criado["id"]
depois = chamar(rota)[1]
assert depois["saldo"] == antes["saldo"] - 1
assert depois["pedidos"] == antes["pedidos"] + 1
print("OK  pedido confirmado e saldo debitado")

assert pedir("CADERNO", depois["saldo"] + 1)[0] == 409
assert chamar(rota)[1] == depois
print("OK  rollback preservou saldo e total de pedidos")
assert pedir("AUSENTE", 1)[0] == 404
assert pedir("CADERNO", 0)[0] == 400
assert chamar(rota)[1] == depois
print("OK  SKU ausente e quantidade zero rejeitados")
