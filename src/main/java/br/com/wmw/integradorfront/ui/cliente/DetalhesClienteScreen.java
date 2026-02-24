package br.com.wmw.integradorfront.ui.cliente;

import java.sql.SQLException;

import br.com.wmw.integradorfront.model.Cliente;
import br.com.wmw.integradorfront.model.StatusCliente;
import br.com.wmw.integradorfront.service.ClienteService;
import br.com.wmw.integradorfront.ui.componentes.BotaoVoltar;
import br.com.wmw.integradorfront.ui.componentes.Header;
import br.com.wmw.integradorfront.util.Colors;
import br.com.wmw.integradorfront.util.Fonts;
import br.com.wmw.integradorfront.util.MaterialConstants;
import br.com.wmw.integradorfront.util.MessageBoxHelper;
import br.com.wmw.integradorfront.util.Validador;
import totalcross.ui.Button;
import totalcross.ui.Container;
import totalcross.ui.Edit;
import totalcross.ui.Label;
import totalcross.ui.MainWindow;
import totalcross.ui.font.Font;

public class DetalhesClienteScreen extends Container {
	private Edit nome;
	private Edit cpfCnpj;
	private Edit tipoPessoa;
	private Edit telefone;
	private Edit email;
	private Label lblNome;
	private Label lblCpfCnpj;
	private Label lblTipoPessoa;
	private Label lblTelefone;
	private Label lblEmail;
	private Cliente cliente;
	private Button btnAtualizar, btnDeletar;

	public DetalhesClienteScreen(Cliente cliente) {
		this.cliente = cliente;
	}

	public void initUI() {
		this.setBackColor(Colors.BACKGROUND);
		new Header(new BotaoVoltar(new ListaClientesScreen()), "Detalhes do Clientes").mostrar(this);

		lblNome = new Label("Nome");
		lblNome.setFont(Fonts.latoMediumDefaultSize);
		lblNome.setForeColor(Colors.PRIMARY);
		lblNome.setFont(Font.getFont(true, lblNome.getFont().size + 7));
		add(lblNome, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.BORDER_SPACING);

		nome = new Edit();
		nome.setText(cliente.getNome());
		nome.setEditable(false);
		nome.captionColor = Colors.PRIMARY;
		nome.setForeColor(Colors.TEXT_PRIMARY);
		nome.setBackColor(Colors.INPUT_BACKGROUND);
		add(nome, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING / 2,
				FILL - MaterialConstants.BORDER_SPACING, MaterialConstants.EDIT_HEIGHT_NO_CAPTION);

		lblTipoPessoa = new Label("Tipo de Pessoa");
		lblTipoPessoa.setFont(Fonts.latoMediumDefaultSize);
		lblTipoPessoa.setForeColor(Colors.PRIMARY);
		lblTipoPessoa.setFont(Font.getFont(true, lblTipoPessoa.getFont().size + 7));
		add(lblTipoPessoa, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING * 2);

		tipoPessoa = new Edit();
		tipoPessoa.setText(cliente.getTipoPessoa().toString());
		tipoPessoa.setEditable(false);
		tipoPessoa.captionColor = Colors.PRIMARY;
		add(tipoPessoa, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING / 2,
				FILL - MaterialConstants.BORDER_SPACING, MaterialConstants.EDIT_HEIGHT_NO_CAPTION);

		if (cliente.getTipoPessoa().toString().equals("FISICA")) {
			cpfCnpj = new Edit("999.999.999-99");
		} else {
			cpfCnpj = new Edit("99.999.999/9999-99");
		}

		lblCpfCnpj = new Label("CPF/CNPJ");
		lblCpfCnpj.setFont(Fonts.latoMediumDefaultSize);
		lblCpfCnpj.setForeColor(Colors.PRIMARY);
		lblCpfCnpj.setFont(Font.getFont(true, lblCpfCnpj.getFont().size + 7));
		add(lblCpfCnpj, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING * 2);

		cpfCnpj.setText(cliente.getCpfCnpj());
		cpfCnpj.setEditable(false);
		cpfCnpj.captionColor = Colors.PRIMARY;
		cpfCnpj.setForeColor(Colors.TEXT_PRIMARY);
		add(cpfCnpj, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING / 2,
				FILL - MaterialConstants.BORDER_SPACING, MaterialConstants.EDIT_HEIGHT_NO_CAPTION, lblCpfCnpj);

		lblTelefone = new Label("Telefone");
		lblTelefone.setFont(Fonts.latoMediumDefaultSize);
		lblTelefone.setForeColor(Colors.PRIMARY);
		lblTelefone.setFont(Font.getFont(true, lblTelefone.getFont().size + 7));
		add(lblTelefone, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING);

		telefone = new Edit("(99) 99999-9999");
		telefone.setText(cliente.getTelefone());
		telefone.setEditable(false);
		telefone.setValidChars(Edit.numbersSet);
		telefone.setMaxLength(11);
		telefone.captionColor = Colors.PRIMARY;
		telefone.setForeColor(Colors.TEXT_PRIMARY);
		add(telefone, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING / 2,
				FILL - MaterialConstants.BORDER_SPACING, MaterialConstants.EDIT_HEIGHT_NO_CAPTION);

		lblEmail = new Label("Email");
		lblEmail.setFont(Fonts.latoMediumDefaultSize);
		lblEmail.setForeColor(Colors.PRIMARY);
		lblEmail.setFont(Font.getFont(true, lblEmail.getFont().size + 7));
		add(lblEmail, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING * 2);

		email = new Edit();
		email.setText(cliente.getEmail());
		email.setEditable(false);
		email.setMaxLength(35);
		email.captionColor = Colors.PRIMARY;
		email.setForeColor(Colors.TEXT_PRIMARY);
		add(email, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING / 2,
				FILL - MaterialConstants.BORDER_SPACING, MaterialConstants.EDIT_HEIGHT_NO_CAPTION);

		btnAtualizar = new Button("Atualizar");
		btnAtualizar.setBackForeColors(Colors.PRIMARY, Colors.WHITE);
		btnAtualizar.setFont(Fonts.latoBoldPlus2);
		btnAtualizar.setFont(Font.getFont(true, btnAtualizar.getFont().size + 7));
		add(btnAtualizar, LEFT + MaterialConstants.BORDER_SPACING, BOTTOM - MaterialConstants.BORDER_SPACING,
				btnAtualizar.getPreferredWidth() <= 48 ? DP + 96 : btnAtualizar.getPreferredWidth(), DP + 54);
		btnAtualizar.addPressListener(e -> {
			if (btnAtualizar.getText().equals("Atualizar")) {
				habilitarEdicao();
			} else {
				salvarEdicao();
			}
		});

		btnDeletar = new Button("Deletar");
		btnDeletar.setBackForeColors(Colors.PRIMARY, Colors.WHITE);
		btnDeletar.setFont(Fonts.latoBoldPlus2);
		btnDeletar.setFont(Font.getFont(true, btnDeletar.getFont().size + 7));
		add(btnDeletar, RIGHT - MaterialConstants.BORDER_SPACING, BOTTOM - MaterialConstants.BORDER_SPACING,
				btnDeletar.getPreferredWidth() <= 48 ? DP + 96 : btnDeletar.getPreferredWidth(), DP + 54);
		btnDeletar.addPressListener((e) -> {
			boolean confirmacao = MessageBoxHelper.confirmar("Aviso",
					"Tem certeza que de deseja excluir este cliente?");
			if (confirmacao) {
				tentarDeletar(cliente);
			}
		});
	}

	private void habilitarEdicao() {
		email.setEditable(true);
		email.setBackColor(Colors.WARNING);
		telefone.setEditable(true);
		telefone.setBackColor(Colors.WARNING);
		telefone.requestFocus();
		btnAtualizar.setText("Salvar");
	}

	private void salvarEdicao() {
		if (!Validador.validarCampos(telefone.getTextWithoutMask(), email.getText())) {
			return;
		}
		cliente.setTelefone(telefone.getTextWithoutMask());

		if (email.getText().trim().isEmpty()) {
			cliente.setEmail(null);
		} else {
			cliente.setEmail(email.getText());
		}

		if (cliente.getStatus().equals(StatusCliente.SINCRONIZADO)) {
			cliente.setStatus(StatusCliente.MODIFICADO);
		}
		tentarAtualizar(cliente);
		desabilitarEdicao();
	}

	private void desabilitarEdicao() {
	    email.setEditable(false);
		email.setBackColor(Colors.WHITE);
		telefone.setEditable(false);
		telefone.setBackColor(Colors.WHITE);
	    btnAtualizar.setText("Atualizar");
	}

	private void tentarAtualizar(Cliente cliente) {
		try {
			ClienteService clienteService = new ClienteService();
			clienteService.atualizar(cliente);
			MessageBoxHelper.mostrarSucesso("Atenção!",
					"Cliente: " + cliente.getNome() + " foi atualizado com sucesso!");
		} catch (SQLException e) {
			MessageBoxHelper.mostrarExcecao(e, true);
		}
	}

	private void tentarDeletar(Cliente cliente) {
		try {
			ClienteService clienteService = new ClienteService();
			clienteService.deletar(cliente);

			MessageBoxHelper.mostrarSucesso("Atenção!",
					"Cliente: " + cliente.getNome() + " foi deletado com sucesso!");
			MainWindow.getMainWindow().swap(new ListaClientesScreen());
		} catch (SQLException e) {
			MessageBoxHelper.mostrarExcecao(e, true);
		}
	}
}
