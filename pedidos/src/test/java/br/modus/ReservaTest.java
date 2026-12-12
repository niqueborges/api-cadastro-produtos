package br.modus;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.server.ResponseStatusException;

class ReservaTest {

	@Test
	void criarDeveLancarNotFoundQuandoSkuNaoExiste() {
		JdbcTemplate db = mock(JdbcTemplate.class);
		when(db.queryForObject(anyString(), eq(Integer.class), eq("INEXISTENTE"))).thenReturn(0);

		Reserva reserva = new Reserva(db);

		ResponseStatusException ex = assertThrows(
				ResponseStatusException.class,
				() -> reserva.criar("INEXISTENTE", 1));

		assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
	}

	@Test
	void criarDeveLancarConflictQuandoEstoqueInsuficiente() {
		JdbcTemplate db = mock(JdbcTemplate.class);
		when(db.queryForObject(anyString(), eq(Integer.class), eq("CADERNO"))).thenReturn(1);
		when(db.update(startsWith("UPDATE estoque"), eq(10), eq("CADERNO"), eq(10))).thenReturn(0);

		Reserva reserva = new Reserva(db);

		ResponseStatusException ex = assertThrows(
				ResponseStatusException.class,
				() -> reserva.criar("CADERNO", 10));

		assertEquals(HttpStatus.CONFLICT, ex.getStatusCode());
	}

	@Test
	void criarDeveRetornarUuidQuandoEstoqueSuficiente() {
		JdbcTemplate db = mock(JdbcTemplate.class);
		when(db.queryForObject(anyString(), eq(Integer.class), eq("CADERNO"))).thenReturn(1);
		when(db.update(startsWith("UPDATE estoque"), eq(2), eq("CADERNO"), eq(2))).thenReturn(1);

		Reserva reserva = new Reserva(db);
		UUID id = reserva.criar("CADERNO", 2);

		assertNotNull(id);
	}
}
