package br.com.wmw.integradorfront.util;

import totalcross.ui.dialog.MessageBox;
import totalcross.ui.font.Font;

public class MessageBoxHelper {

	public static void mostrarSucesso(String titulo, String mensagem) {
		MessageBox mb = new MessageBox(titulo, mensagem);
		mb.setBackForeColors(Colors.SUCCESS, Colors.WHITE);
		mb.buttonForeColor = Colors.WHITE;
		mb.messageForeColor = Colors.WHITE;
		mb.titleFont = Font.getFont(true, mb.getFont().size + 7);
		mb.messageFont = Font.getFont(true, mb.getFont().size + 5);
		mb.buttonsFont = Font.getFont(true, mb.getFont().size + 5);
		mb.popup();
	}

	public static void mostrarErro(String titulo, String mensagem) {
		MessageBox mb = new MessageBox(titulo, mensagem);
		mb.setBackForeColors(Colors.ERROR, Colors.WHITE);
		mb.buttonForeColor = Colors.WHITE;
		mb.messageForeColor = Colors.WHITE;
		mb.titleFont = Font.getFont(true, mb.getFont().size + 7);
		mb.messageFont = Font.getFont(true, mb.getFont().size + 5);
		mb.buttonsFont = Font.getFont(true, mb.getFont().size + 5);
		mb.popup();
	}

	public static void mostrarAviso(String titulo, String mensagem) {
		MessageBox mb = new MessageBox(titulo, mensagem);
		mb.setBackForeColors(Colors.WARNING, Colors.TEXT_PRIMARY);
		mb.buttonForeColor = Colors.TEXT_PRIMARY;
		mb.messageForeColor = Colors.TEXT_PRIMARY;
		mb.titleFont = Font.getFont(true, mb.getFont().size + 7);
		mb.messageFont = Font.getFont(true, mb.getFont().size + 5);
		mb.buttonsFont = Font.getFont(true, mb.getFont().size + 5);
		mb.popup();
	}

	public static void mostrarInfo(String titulo, String mensagem) {
		MessageBox mb = new MessageBox(titulo, mensagem);
		mb.setBackForeColors(Colors.INFO, Colors.WHITE);
		mb.buttonForeColor = Colors.WHITE;
		mb.messageForeColor = Colors.WHITE;
		mb.titleFont = Font.getFont(true, mb.getFont().size + 7);
		mb.messageFont = Font.getFont(true, mb.getFont().size + 5);
		mb.buttonsFont = Font.getFont(true, mb.getFont().size + 5);
		mb.popup();
	}

	public static boolean confirmar(String titulo, String mensagem) {
		MessageBox mb = new MessageBox(titulo, mensagem, new String[] { "Sim", "Não" });
		mb.setBackForeColors(Colors.PRIMARY, Colors.WHITE);
		mb.buttonForeColor = Colors.WHITE;
		mb.messageForeColor = Colors.WHITE;
		mb.titleFont = Font.getFont(true, mb.getFont().size + 7);
		mb.messageFont = Font.getFont(true, mb.getFont().size + 5);
		mb.buttonsFont = Font.getFont(true, mb.getFont().size + 5);
		mb.popup();
		return mb.getPressedButtonIndex() == 0;
	}

	public static void mostrarExcecao(Exception e, boolean incluirStackTrace) {
		String mensagem = e.getMessage();

		if (incluirStackTrace && e.getStackTrace() != null && e.getStackTrace().length > 0) {
			StackTraceElement[] stack = e.getStackTrace();
			StringBuilder sb = new StringBuilder(mensagem != null ? mensagem : e.getClass().getSimpleName());
			sb.append("\n\n");

			int linhas = Math.min(3, stack.length);
			for (int i = 0; i < linhas; i++) {
				sb.append(stack[i].toString()).append("\n");
			}
			mensagem = sb.toString();
		}

		MessageBox mb = new MessageBox("Erro", mensagem != null ? mensagem : "Erro desconhecido");
		mb.setBackForeColors(Colors.ERROR, Colors.WHITE);
		mb.buttonForeColor = Colors.WHITE;
		mb.messageForeColor = Colors.WHITE;
		mb.titleFont = Font.getFont(true, mb.getFont().size + 7);
		mb.messageFont = Font.getFont(true, mb.getFont().size + 5);
		mb.buttonsFont = Font.getFont(true, mb.getFont().size + 5);
		mb.popup();
	}

}
