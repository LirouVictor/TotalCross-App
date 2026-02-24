package br.com.wmw.integradorfront.util;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class ValidadorTest {

	@Test
	public void testValidarCpf_Validos() {
		assertTrue(Validador.validarCpfSilencioso("111.444.777-35")); // formatado
		assertTrue(Validador.validarCpfSilencioso("11144477735")); // sem formatação
		assertTrue(Validador.validarCpfSilencioso("529.982.247-25"));
		assertTrue(Validador.validarCpfSilencioso("52998224725"));
	}

	@Test
	public void testValidarCpf_Invalidos() {
		assertFalse(Validador.validarCpfSilencioso("111.444.777-36")); // dígito verificador errado
		assertFalse(Validador.validarCpfSilencioso("111.111.111-11")); // sequência repetida
		assertFalse(Validador.validarCpfSilencioso("000.000.000-00")); // zeros
		assertFalse(Validador.validarCpfSilencioso("123.456.789-00")); // inválido
		assertFalse(Validador.validarCpfSilencioso("123")); // tamanho errado
		assertFalse(Validador.validarCpfSilencioso("abc.def.ghi-jk")); // letras
	}

	@Test
	public void testValidarCpf_NuloOuVazio() {
		assertFalse(Validador.validarCpfSilencioso(null));
		assertFalse(Validador.validarCpfSilencioso(""));
		assertFalse(Validador.validarCpfSilencioso("   ")); // espaços em branco
	}

	@Test
	public void testValidarCnpj_Validos() {
		assertTrue(Validador.validarCnpjSilencioso("11.222.333/0001-81")); // formatado
		assertTrue(Validador.validarCnpjSilencioso("11222333000181")); // sem formatação
		assertTrue(Validador.validarCnpjSilencioso("34.028.316/0001-03"));
		assertTrue(Validador.validarCnpjSilencioso("34028316000103"));
	}

	@Test
	public void testValidarCnpj_Invalidos() {
		assertFalse(Validador.validarCnpjSilencioso("11.222.333/0001-82")); // dígito errado
		assertFalse(Validador.validarCnpjSilencioso("11.111.111/1111-11")); // sequência repetida
		assertFalse(Validador.validarCnpjSilencioso("00.000.000/0000-00")); // zeros
		assertFalse(Validador.validarCnpjSilencioso("12.345.678/9012-34")); // inválido
		assertFalse(Validador.validarCnpjSilencioso("123")); // tamanho errado
	}

	@Test
	public void testValidarCnpj_NuloOuVazio() {
		assertFalse(Validador.validarCnpjSilencioso(null));
		assertFalse(Validador.validarCnpjSilencioso(""));
		assertFalse(Validador.validarCnpjSilencioso("   "));
	}

	@Test
	public void testValidarEmail_Validos() {
		assertTrue(Validador.validarEmailSilencioso("teste@exemplo.com"));
		assertTrue(Validador.validarEmailSilencioso("usuario.nome@empresa.com.br"));
		assertTrue(Validador.validarEmailSilencioso("email+tag@dominio.co"));
	}

	@Test
	public void testValidarEmail_Invalidos() {
		assertFalse(Validador.validarEmailSilencioso("email")); // sem @
		assertFalse(Validador.validarEmailSilencioso("@dominio.com")); // sem usuário
		assertFalse(Validador.validarEmailSilencioso("email@")); // sem domínio
		assertFalse(Validador.validarEmailSilencioso("email@dominio")); // sem extensão
		assertFalse(Validador.validarEmailSilencioso("email @dominio.com")); // espaço
		assertFalse(Validador.validarEmailSilencioso("email@@dominio.com")); // duplo @
	}

	@Test
	public void testValidarEmail_NuloOuVazio() {
		assertFalse(Validador.validarEmailSilencioso(null));
		assertFalse(Validador.validarEmailSilencioso(""));
		assertFalse(Validador.validarEmailSilencioso("   "));
	}

	@Test
	public void testValidarTelefone_Validos() {
		// Celular com 9 dígitos (11 dígitos total)
		assertTrue(Validador.validarTelefoneSilencioso("(48) 99999-9999"));
		assertTrue(Validador.validarTelefoneSilencioso("48999999999"));

		// Fixo com 8 dígitos (10 dígitos total)
		assertTrue(Validador.validarTelefoneSilencioso("(48) 3333-4444"));
		assertTrue(Validador.validarTelefoneSilencioso("4833334444"));

		// Diferentes formatos válidos
		assertTrue(Validador.validarTelefoneSilencioso("48 99999-9999"));
		assertTrue(Validador.validarTelefoneSilencioso("(48)999999999"));
	}

	@Test
	public void testValidarTelefone_Invalidos() {
		assertFalse(Validador.validarTelefoneSilencioso("123")); // muito curto
		assertFalse(Validador.validarTelefoneSilencioso("12345678901234"));// muito longo
		assertFalse(Validador.validarTelefoneSilencioso("(48) 9999-999")); // faltam dígitos
		assertFalse(Validador.validarTelefoneSilencioso("abcd-efgh")); // letras
	}

	@Test
	public void testValidarTelefone_NuloOuVazio() {
		assertFalse(Validador.validarTelefoneSilencioso(null));
		assertFalse(Validador.validarTelefoneSilencioso(""));
		assertFalse(Validador.validarTelefoneSilencioso("   "));
	}
}
