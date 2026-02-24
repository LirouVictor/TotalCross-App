package br.com.wmw.integradorfront.util;

public class Validador {

	public static boolean validarCampos(String telefone, String email) {
		if (telefone.trim().isEmpty()) {
			MessageBoxHelper.mostrarAviso("Atenção!", "O campo Telefone é obrigatório!");
			return false;
		}

		if (telefone.length() < 10 || telefone.length() > 11) {
			MessageBoxHelper.mostrarAviso("Atenção!", "Telefone deve ter 10 ou 11 dígitos!");
			return false;
		}

		if (!email.trim().isEmpty()) {
			if (!validarEmail(email)) {
				return false;
			}
		}

		return true;
	}

	public static boolean validarCampos(String nome, String telefone, String email, String cpfCnpj, String tipoPessoa) {
		if (nome.trim().isEmpty()) {
			MessageBoxHelper.mostrarAviso("Atenção!", "O campo Nome é obrigatório!");
			return false;
		}

		if (telefone.trim().isEmpty()) {
			MessageBoxHelper.mostrarAviso("Atenção!", "O campo Telefone é obrigatório!");
			return false;
		}

		if (telefone.length() < 10 || telefone.length() > 11) {
			MessageBoxHelper.mostrarAviso("Atenção!", "Telefone deve ter 10 ou 11 dígitos!");
			return false;
		}

		if (!email.trim().isEmpty()) {
			if (!validarEmail(email)) {
				return false;
			}
		}

		if (cpfCnpj.trim().isEmpty()) {
			MessageBoxHelper.mostrarAviso("Atenção!", "O campo Cpf/Cpnj é obrigatório!");
			return false;
		}

		if (tipoPessoa.equals("FISICA") && cpfCnpj.length() != 11) {
			MessageBoxHelper.mostrarAviso("Atenção!", "CPF deve ter exatamente 11 dígitos!");
			return false;
		} else if (tipoPessoa.equals("FISICA") && cpfCnpj.length() == 11) {
			if (!validarCPF(cpfCnpj)) {
				return false;
			}
		}

		if (tipoPessoa.equals("JURIDICA") && cpfCnpj.length() != 14) {
			MessageBoxHelper.mostrarAviso("Atenção!", "CNPJ deve ter exatamente 14 dígitos!");
			return false;
		} else if (tipoPessoa.equals("JURIDICA") && cpfCnpj.length() == 14) {
			if (!validarCNPJ(cpfCnpj)) {
				return false;
			}
		}

		return true;
	}

	public static boolean validarCPF(String cpf) {
		if (cpf.matches("(\\d)\\1{10}") || cpf.matches("(\\d)\\1{13}")) {
			MessageBoxHelper.mostrarAviso("Atenção!", "CPF inválido, números repetidos");
			return false;
		}

		if (!validaCalculoCpf(cpf)) {
			MessageBoxHelper.mostrarAviso("Atenção!",
					"CPF inválido, os números digitados não formam um CPF válido. Revisar dígito verificador.");
			return false;
		}

		return true;
	}

	//Metodos para testes
	public static boolean validarCpfSilencioso(String cpf) {
		if (cpf == null || cpf.trim().isEmpty()) {
			return false;
		}

		String cpfLimpo = cpf.replaceAll("[^0-9]", "");

		if (cpfLimpo.length() != 11) {
			return false;
		}

		if (cpfLimpo.matches("(\\d)\\1{10}")) {
			return false;
		}

		return validaCalculoCpf(cpfLimpo);
	}

	public static boolean validarCnpjSilencioso(String cnpj) {
		if (cnpj == null || cnpj.trim().isEmpty()) {
			return false;
		}

		String cnpjLimpo = cnpj.replaceAll("[^0-9]", "");

		if (cnpjLimpo.length() != 14) {
			return false;
		}

		if (cnpjLimpo.matches("(\\d)\\1{13}")) {
			return false;
		}

		return validaCalculoCnpj(cnpjLimpo);
	}

	public static boolean validarEmailSilencioso(String email) {
		if (email == null || email.trim().isEmpty()) {
			return false;
		}

		String regex = "^[\\w!#$%&'*+/=?^_{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_{|}~-]+)*@(?:[\\w-]+\\.)+[a-zA-Z]{2,63}$";
		return email.matches(regex);
	}

	public static boolean validarTelefoneSilencioso(String telefone) {
		if (telefone == null || telefone.trim().isEmpty()) {
			return false;
		}

		String telefoneLimpo = telefone.replaceAll("[^0-9]", "");

		return telefoneLimpo.length() == 10 || telefoneLimpo.length() == 11;
	}

	//Metodos auxiliares privados
	private static boolean validaCalculoCpf(String cpf) {
		// Calculando primeiro dígito
		int soma = 0;
		int peso = 10;
		for (int i = 0; i < 9; i++) {
			soma += (cpf.charAt(i) - '0') * peso;
			peso--;
		}
		int resto = (soma * 10) % 11;
		int digito1 = (resto == 10) ? 0 : resto;

		// Calculando segundo dígito
		soma = 0;
		peso = 11;
		for (int i = 0; i < 10; i++) {
			soma += (cpf.charAt(i) - '0') * peso;
			peso--;
		}
		resto = (soma * 10) % 11;
		int digito2 = (resto == 10) ? 0 : resto;

		// Validando valor dos digitos com suas posições
		if (digito1 == (cpf.charAt(9) - '0') && digito2 == (cpf.charAt(10) - '0')) {
			return true;
		}
		return false;
	}

	public static boolean validarCNPJ(String cnpj) {
		if (cnpj.matches("(\\d)\\1{10}") || cnpj.matches("(\\d)\\1{13}")) {
			MessageBoxHelper.mostrarAviso("Atenção!", "CNPJ inválido, números repetidos");
			return false;
		}

		if (!validaCalculoCnpj(cnpj)) {
			MessageBoxHelper.mostrarAviso("Atenção!",
					"CNPJ inválido, os números digitados não formam um CNPJ válido. Revisar dígito verificador.");
			return false;
		}

		return true;
	}

	private static boolean validaCalculoCnpj(String cnpj) {
		// Calculando primeiro dígito
		int soma = 0;
		int[] pesoPrimeiro = { 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2 };

		for (int i = 0; i < 12; i++) {
			soma += (cnpj.charAt(i) - '0') * pesoPrimeiro[i];
		}

		int resto = soma % 11;
		int digito1 = (resto < 2) ? 0 : (11 - resto);

		// Calculando segundo dígito
		soma = 0;
		int[] pesoSegundo = { 6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2 };

		for (int i = 0; i < 13; i++) {
			soma += (cnpj.charAt(i) - '0') * pesoSegundo[i];
		}

		resto = soma % 11;
		int digito2 = (resto < 2) ? 0 : (11 - resto);

		// Validando valor dos digitos com suas posições
		if (digito1 == (cnpj.charAt(12) - '0') && digito2 == (cnpj.charAt(13) - '0')) {
			return true;
		}

		return false;
	}

	public static boolean validarEmail(String email) {
		String regex = "^[\\w!#$%&'*+/=?^_{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_{|}~-]+)*@(?:[\\w-]+\\.)+[a-zA-Z]{2,63}$";
		if (!email.matches(regex)) {
			MessageBoxHelper.mostrarAviso("Atenção!",
					"Por favor, insira um e-mail válido (exemplo: nome@dominio.com). Verifique se não há espaços ou caracteres especiais incorretos.");
			return false;
		}
		return true;
	}

}
