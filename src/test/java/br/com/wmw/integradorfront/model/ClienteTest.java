package br.com.wmw.integradorfront.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class ClienteTest {

	private Cliente cliente;

	@Before
	public void setUp() {
		cliente = new Cliente();
	}

	@Test
	public void testSetGet_IdLocal() {
		cliente.setIdLocal(1L);
		assertEquals(Long.valueOf(1L), cliente.getIdLocal());
	}

	@Test
	public void testSetGet_IdServidor() {
		cliente.setIdServidor(100L);
		assertEquals(Long.valueOf(100L), cliente.getIdServidor());
	}

	@Test
	public void testSetGet_Nome() {
		cliente.setNome("João Silva");
		assertEquals("João Silva", cliente.getNome());
	}

	@Test
	public void testSetGet_TipoPessoa() {
		cliente.setTipoPessoa(TipoPessoa.FISICA);
		assertEquals(TipoPessoa.FISICA, cliente.getTipoPessoa());

		cliente.setTipoPessoa(TipoPessoa.JURIDICA);
		assertEquals(TipoPessoa.JURIDICA, cliente.getTipoPessoa());
	}

	@Test
	public void testSetGet_CpfCnpj() {
		cliente.setCpfCnpj("111.444.777-35");
		assertEquals("111.444.777-35", cliente.getCpfCnpj());
	}

	@Test
	public void testSetGet_Telefone() {
		cliente.setTelefone("(48) 99999-9999");
		assertEquals("(48) 99999-9999", cliente.getTelefone());
	}

	@Test
	public void testSetGet_Email() {
		cliente.setEmail("joao@exemplo.com");
		assertEquals("joao@exemplo.com", cliente.getEmail());
	}

	@Test
	public void testSetGet_Status() {
		cliente.setStatus(StatusCliente.NOVO);
		assertEquals(StatusCliente.NOVO, cliente.getStatus());

		cliente.setStatus(StatusCliente.SINCRONIZADO);
		assertEquals(StatusCliente.SINCRONIZADO, cliente.getStatus());
	}

	@Test
	public void testSetGet_VistoNoSync() {
		cliente.setVistoNoSync(true);
		assertTrue(cliente.isVistoNoSync());

		cliente.setVistoNoSync(false);
		assertFalse(cliente.isVistoNoSync());
	}

	@Test
	public void testCliente_PessoaFisica_Completo() {
		cliente.setIdLocal(1L);
		cliente.setNome("Maria Santos");
		cliente.setTipoPessoa(TipoPessoa.FISICA);
		cliente.setCpfCnpj("111.444.777-35");
		cliente.setTelefone("(48) 98765-4321");
		cliente.setEmail("maria@exemplo.com");
		cliente.setStatus(StatusCliente.NOVO);
		cliente.setVistoNoSync(false);

		assertEquals(Long.valueOf(1L), cliente.getIdLocal());
		assertEquals("Maria Santos", cliente.getNome());
		assertEquals(TipoPessoa.FISICA, cliente.getTipoPessoa());
		assertEquals("111.444.777-35", cliente.getCpfCnpj());
		assertEquals("(48) 98765-4321", cliente.getTelefone());
		assertEquals("maria@exemplo.com", cliente.getEmail());
		assertEquals(StatusCliente.NOVO, cliente.getStatus());
		assertFalse(cliente.isVistoNoSync());
	}

	@Test
	public void testCliente_PessoaJuridica_Completo() {
		cliente.setIdLocal(2L);
		cliente.setIdServidor(50L);
		cliente.setNome("Empresa XYZ Ltda");
		cliente.setTipoPessoa(TipoPessoa.JURIDICA);
		cliente.setCpfCnpj("11.222.333/0001-81");
		cliente.setTelefone("(48) 3333-4444");
		cliente.setEmail("contato@empresa.com");
		cliente.setStatus(StatusCliente.SINCRONIZADO);
		cliente.setVistoNoSync(true);

		assertEquals(Long.valueOf(2L), cliente.getIdLocal());
		assertEquals(Long.valueOf(50L), cliente.getIdServidor());
		assertEquals("Empresa XYZ Ltda", cliente.getNome());
		assertEquals(TipoPessoa.JURIDICA, cliente.getTipoPessoa());
		assertEquals("11.222.333/0001-81", cliente.getCpfCnpj());
		assertEquals("(48) 3333-4444", cliente.getTelefone());
		assertEquals("contato@empresa.com", cliente.getEmail());
		assertEquals(StatusCliente.SINCRONIZADO, cliente.getStatus());
		assertTrue(cliente.isVistoNoSync());
	}

	@Test
	public void testCliente_CamposOpcionaisNulos() {
		cliente.setIdLocal(3L);
		cliente.setIdServidor(null); // servidor pode ser null
		cliente.setNome("Cliente Teste");
		cliente.setTipoPessoa(TipoPessoa.FISICA);
		cliente.setCpfCnpj("111.444.777-35");
		cliente.setTelefone("(48) 3333-4444");
		cliente.setEmail(null); // email opcional
		cliente.setStatus(StatusCliente.NOVO);

		assertNull(cliente.getIdServidor());
		assertNull(cliente.getEmail());
		assertNotNull(cliente.getTelefone());
		assertNotNull(cliente.getNome());
		assertNotNull(cliente.getCpfCnpj());
	}

	@Test
	public void testCliente_ValoresPadrao() {
		Cliente novoCliente = new Cliente();

		assertNull(novoCliente.getIdLocal());
		assertNull(novoCliente.getIdServidor());
		assertNull(novoCliente.getNome());
		assertNull(novoCliente.getTipoPessoa());
		assertNull(novoCliente.getCpfCnpj());
		assertNull(novoCliente.getTelefone());
		assertNull(novoCliente.getEmail());
		assertNull(novoCliente.getStatus());
		assertFalse(novoCliente.isVistoNoSync());
	}
}
