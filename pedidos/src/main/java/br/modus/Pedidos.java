package br.modus;

import java.util.Map;
import java.util.UUID;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class Pedidos {
    record Entrada(@NotBlank @Size(max = 32) String sku,
                   @Positive int quantidade) {}
    record Criado(UUID id) {}
    private final Reserva reserva;
    private final JdbcTemplate db;
    Pedidos(Reserva reserva, JdbcTemplate db) {
        this.reserva = reserva;
        this.db = db;
    }

    @PostMapping("/pedidos")
    @ResponseStatus(HttpStatus.CREATED)
    Criado criar(@Valid @RequestBody Entrada e) {
        return new Criado(reserva.criar(e.sku(), e.quantidade()));
    }

    @GetMapping("/estoque/{sku}")
    Map<String, Object> consultar(@PathVariable String sku) {
        var linhas = db.queryForList("""
                SELECT e.sku, e.saldo, count(p.id) AS pedidos
                FROM estoque e LEFT JOIN pedido p ON p.sku = e.sku
                WHERE e.sku = ? GROUP BY e.sku, e.saldo
                """, sku);
        if (linhas.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return linhas.get(0);
    }
}
