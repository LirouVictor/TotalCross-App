package br.com.wmw.integradorfront.ui.componentes;

import br.com.wmw.integradorfront.model.Cliente;
import br.com.wmw.integradorfront.model.TipoPessoa;
import br.com.wmw.integradorfront.ui.cliente.DetalhesClienteScreen;
import br.com.wmw.integradorfront.util.Colors;
import br.com.wmw.integradorfront.util.Fonts;
import br.com.wmw.integradorfront.util.MaterialConstants;
import totalcross.ui.Container;
import totalcross.ui.Label;
import totalcross.ui.MainWindow;
import totalcross.ui.event.Event;
import totalcross.ui.event.PenEvent;
import totalcross.ui.font.Font;

public class ClienteItem extends Container {
	private Cliente cliente;
	private boolean isDragging = false;

	public ClienteItem(Cliente cliente) {
		this.cliente = cliente;

		corFundoClienteItem(cliente);

		setBorderStyle(BORDER_TOP);

		Label lblNome = new Label(cliente.getNome(), LEFT);
		lblNome.setFont(Fonts.latoBoldPlus2);
		lblNome.setFont(Font.getFont(true, lblNome.getFont().size + 6));
		lblNome.setForeColor(Colors.TEXT_PRIMARY);
		lblNome.transparentBackground = true;
		add(lblNome, LEFT + MaterialConstants.COMPONENT_SPACING, TOP + 4, PREFERRED,
				PREFERRED);

		String cpfCnpjFormatado = formatarCpfCnpj(cliente.getCpfCnpj(), cliente.getTipoPessoa());
		Label lblDoc = new Label(cpfCnpjFormatado, LEFT);
		lblDoc.setFont(Fonts.latoRegularDefaultSize);
		lblDoc.setFont(Font.getFont(true, lblDoc.getFont().size + 4));
		lblDoc.setForeColor(Colors.TEXT_PRIMARY);
		lblDoc.transparentBackground = true;
		add(lblDoc, LEFT + MaterialConstants.COMPONENT_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING / 2);

		String telFormatado = formatarTelefone(cliente.getTelefone());
		Label lblTel = new Label(telFormatado, LEFT);
		lblTel.setFont(Fonts.latoRegularDefaultSize);
		lblTel.setFont(Font.getFont(true, lblTel.getFont().size + 4));
		lblTel.setForeColor(Colors.BLACK);
		lblTel.transparentBackground = true;
		add(lblTel, AFTER + MaterialConstants.COMPONENT_SPACING, SAME);
	}

	private void corFundoClienteItem(Cliente cliente) {
		switch (cliente.getStatus()) {
		case SINCRONIZADO:
			setBackColor(Colors.STATUS_SINCRONIZADO);
			borderColor = Colors.STATUS_SINCRONIZADO;
			break;
		case NOVO:
			setBackColor(Colors.STATUS_NOVO);
			borderColor = Colors.STATUS_NOVO;
			break;
		case MODIFICADO:
			setBackColor(Colors.STATUS_MODIFICADO);
			borderColor = Colors.STATUS_MODIFICADO;
			break;
		default:
			setBackColor(Colors.WHITE);
			borderColor = Colors.WHITE;
		}
	}

	public void onEvent(Event e) {
		switch (e.type) {
		case PenEvent.PEN_DOWN:
			isDragging = false;
			setBackColor(Colors.GRAY);
			borderColor = Colors.GRAY;
			repaint();
			break;

		case PenEvent.PEN_DRAG_START:
			isDragging = true;
			setBackColor(Colors.GRAY);
			borderColor = Colors.GRAY;
			repaint();
			break;

		case PenEvent.PEN_UP:
			corFundoClienteItem(cliente);
			repaint();

			if (!isDragging) {
				MainWindow.getMainWindow().swap(new DetalhesClienteScreen(cliente));
			}
			break;
		}
	}

	private String formatarCpfCnpj(String cpfCnpj, TipoPessoa tipo) {
		if (tipo == TipoPessoa.FISICA) {
			return cpfCnpj.substring(0, 3) + "." + cpfCnpj.substring(3, 6) + "." + cpfCnpj.substring(6, 9) + "-"
					+ cpfCnpj.substring(9, 11);
		} else {
			return cpfCnpj.substring(0, 2) + "." + cpfCnpj.substring(2, 5) + "." + cpfCnpj.substring(5, 8) + "/"
					+ cpfCnpj.substring(8, 12) + "-" + cpfCnpj.substring(12, 14);
		}
	}

	private String formatarTelefone(String telefone) {
		if (telefone.length() == 11) {
			// Celular: (DD) 9XXXX-XXXX
			return "(" + telefone.substring(0, 2) + ") " + telefone.substring(2, 7) + "-" + telefone.substring(7, 11);
		} else {
			// Fixo: (DD) XXXX-XXXX
			return "(" + telefone.substring(0, 2) + ") " + telefone.substring(2, 6) + "-" + telefone.substring(6, 10);
		}
	}
}