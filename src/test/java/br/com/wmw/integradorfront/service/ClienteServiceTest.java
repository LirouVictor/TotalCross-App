package br.com.wmw.integradorfront.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import br.com.wmw.integradorfront.dao.ClienteDao;
import br.com.wmw.integradorfront.model.Cliente;
import br.com.wmw.integradorfront.model.StatusCliente;
import br.com.wmw.integradorfront.model.TipoPessoa;

public class ClienteServiceTest {

	@Mock
	private ClienteDao clienteDaoMock;

	private ClienteService service;

	@Before
	public void setUp() {
		MockitoAnnotations.initMocks(this);
		service = new ClienteService(clienteDaoMock);
	}

	@Test
	public void testInserir_Sucesso() throws SQLException {
		Cliente cliente = criarClienteTeste();
		when(clienteDaoMock.inserir(cliente)).thenReturn(true);
		service.inserir(cliente);
		verify(clienteDaoMock, times(1)).inserir(cliente);
	}

	@Test(expected = SQLException.class)
	public void testInserir_ComErro() throws SQLException {
		Cliente cliente = criarClienteTeste();
		when(clienteDaoMock.inserir(cliente)).thenThrow(new SQLException("Erro no banco"));
		service.inserir(cliente);
	}

	@Test
	public void testAtualizar_Sucesso() throws SQLException {
		Cliente cliente = criarClienteTeste();
		cliente.setIdLocal(1L);
		cliente.setTelefone("(48) 99999-9999");
		cliente.setEmail("novo@email.com");
		cliente.setStatus(StatusCliente.MODIFICADO);

		doNothing().when(clienteDaoMock).atualizar(cliente.getTelefone(), cliente.getEmail(), cliente.getStatus(),
				cliente.getIdLocal());
		service.atualizar(cliente);
		verify(clienteDaoMock, times(1)).atualizar(eq("(48) 99999-9999"), eq("novo@email.com"),
				eq(StatusCliente.MODIFICADO), eq(1L));
	}

	@Test
	public void testDeletar_ClienteNaoSincronizado() throws SQLException {
		Cliente cliente = criarClienteTeste();
		cliente.setIdLocal(1L);
		cliente.setIdServidor(null); // não tem id no servidor

		doNothing().when(clienteDaoMock).deletar(1L);
		service.deletar(cliente);

		// Deve deletar fisicamente
		verify(clienteDaoMock, times(1)).deletar(1L);
		// NÃO deve atualizar status
		verify(clienteDaoMock, never()).atualizarComStatusDeletado(anyLong(), any());
	}

	@Test
	public void testDeletar_ClienteSincronizado() throws SQLException {
		Cliente cliente = criarClienteTeste();
		cliente.setIdLocal(1L);
		cliente.setIdServidor(100L); // tem id no servidor
		cliente.setStatus(StatusCliente.SINCRONIZADO);

		doNothing().when(clienteDaoMock).atualizarComStatusDeletado(1L, StatusCliente.DELETADO);
		service.deletar(cliente);

		// Deve marcar como DELETADO (não deletar fisicamente)
		verify(clienteDaoMock, times(1)).atualizarComStatusDeletado(1L, StatusCliente.DELETADO);

		// NÃO deve deletar fisicamente
		verify(clienteDaoMock, never()).deletar(anyLong());

		// Verifica que o status do cliente foi alterado
		assertEquals(StatusCliente.DELETADO, cliente.getStatus());
	}

	@Test
	public void testListar_ComResultados() throws SQLException {
		List<Cliente> clientesMock = Arrays.asList(criarClienteComId(1L, "Cliente A"),
				criarClienteComId(2L, "Cliente B"), criarClienteComId(3L, "Cliente C"));

		when(clienteDaoMock.listar()).thenReturn(clientesMock);
		List<Cliente> resultado = service.listar();
		assertNotNull(resultado);
		assertEquals(3, resultado.size());
		assertEquals("Cliente A", resultado.get(0).getNome());
		assertEquals("Cliente B", resultado.get(1).getNome());
		assertEquals("Cliente C", resultado.get(2).getNome());
		verify(clienteDaoMock, times(1)).listar();
	}

	@Test
	public void testListar_Vazio() throws SQLException {
		when(clienteDaoMock.listar()).thenReturn(Arrays.asList());
		List<Cliente> resultado = service.listar();
		assertNotNull(resultado);
		assertTrue(resultado.isEmpty());
	}

	@Test
	public void testContarTodos() throws SQLException {
		when(clienteDaoMock.contarTodos()).thenReturn(15);
		int total = service.contarTodos();
		assertEquals(15, total);
		verify(clienteDaoMock, times(1)).contarTodos();
	}

	@Test
	public void testContarNaoSincronizados() throws SQLException {
		when(clienteDaoMock.contarNaoSincronizados()).thenReturn(7);
		int naoSinc = service.contarNaoSincronizados();
		assertEquals(7, naoSinc);
		verify(clienteDaoMock, times(1)).contarNaoSincronizados();
	}

	private Cliente criarClienteTeste() {
		Cliente cliente = new Cliente();
		cliente.setNome("Cliente Teste");
		cliente.setTipoPessoa(TipoPessoa.FISICA);
		cliente.setCpfCnpj("111.444.777-35");
		cliente.setTelefone("(48) 98765-4321");
		cliente.setEmail("teste@exemplo.com");
		cliente.setStatus(StatusCliente.NOVO);
		return cliente;
	}

	private Cliente criarClienteComId(Long id, String nome) {
		Cliente cliente = criarClienteTeste();
		cliente.setIdLocal(id);
		cliente.setNome(nome);
		return cliente;
	}
}
