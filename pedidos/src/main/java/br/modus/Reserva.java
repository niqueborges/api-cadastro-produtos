package br.modus;

import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class Reserva {
    private final JdbcTemplate db;
    Reserva(JdbcTemplate db) { this.db = db; }

    @Transactional
    public UUID criar(String sku, int quantidade) {
        var existe = db.queryForObject(
                "SELECT count(*) FROM estoque WHERE sku = ?",
                Integer.class, sku);
        if (existe == 0)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "SKU desconhecido");

        var id = UUID.randomUUID();
        db.update("INSERT INTO pedido VALUES (?, ?, ?)",
                id, sku, quantidade);
        int linhas = db.update("""
                UPDATE estoque SET saldo = saldo - ?
                WHERE sku = ? AND saldo >= ?
                """, quantidade, sku, quantidade);
        if (linhas == 0)
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Estoque insuficiente");
        return id;
    }
}