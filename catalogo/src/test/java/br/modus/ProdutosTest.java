package br.modus;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

class ProdutosTest {

	@Test
	void cadastrarDeveGerarUuidERetornarProdutoComNomeLimpo() {
		JdbcTemplate db = mock(JdbcTemplate.class);
		Produtos controller = new Produtos(db);

		Produtos.Produto resultado = controller.cadastrar(new Produtos.Entrada("  Caderno  ", 1290));

		assertNotNull(resultado.id());
		assertEquals("Caderno", resultado.nome());
		assertEquals(1290, resultado.centavos());
		verify(db).update(
				eq("INSERT INTO produto VALUES (?, ?, ?)"),
				eq(resultado.id()),
				eq("Caderno"),
				eq(1290));
	}

	@Test
	@SuppressWarnings("unchecked")
	void listarDeveRetornarProdutosDoBanco() {
		JdbcTemplate db = mock(JdbcTemplate.class);
		List<Produtos.Produto> esperado = List.of(
				new Produtos.Produto(UUID.randomUUID(), "Caderno", 1290));
		when(db.query(anyString(), any(RowMapper.class))).thenReturn(esperado);

		Produtos controller = new Produtos(db);
		List<Produtos.Produto> resultado = controller.listar();

		assertEquals(esperado, resultado);
	}
}
