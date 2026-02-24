package br.com.wmw.integradorfront.ui.cliente;

import java.sql.SQLException;

import br.com.wmw.integradorfront.model.Cliente;
import br.com.wmw.integradorfront.model.StatusCliente;
import br.com.wmw.integradorfront.model.TipoPessoa;
import br.com.wmw.integradorfront.service.ClienteService;
import br.com.wmw.integradorfront.ui.HomeScreen;
import br.com.wmw.integradorfront.ui.componentes.BotaoVoltar;
import br.com.wmw.integradorfront.ui.componentes.Header;
import br.com.wmw.integradorfront.util.Colors;
import br.com.wmw.integradorfront.util.Fonts;
import br.com.wmw.integradorfront.util.MaterialConstants;
import br.com.wmw.integradorfront.util.MessageBoxHelper;
import br.com.wmw.integradorfront.util.Validador;
import totalcross.ui.Button;
import totalcross.ui.ComboBox;
import totalcross.ui.Container;
import totalcross.ui.Edit;
import totalcross.ui.Label;
import totalcross.ui.font.Font;

public class CadastroClienteScreen extends Container {
	private Edit nome;
	private Edit cpfCnpj;
	private Edit telefone;
	private Edit email;
	private Label lblNome;
	private Label lblCpfCnpj;
	private Label lblTipoPessoa;
	private Label lblTelefone;
	private Label lblEmail;
	private ComboBox tipoPessoa;
	private Button btnCadastrar;

	public CadastroClienteScreen() {

	}

	public void initUI() {
		this.setBackColor(Colors.BACKGROUND);
		new Header(new BotaoVoltar(new HomeScreen()), "Cadastro de Clientes").mostrar(this);

		lblNome = new Label("Nome *");
		lblNome.setFont(Fonts.latoMediumDefaultSize);
		lblNome.setForeColor(Colors.PRIMARY);
		lblNome.setFont(Font.getFont(true, lblNome.getFont().size + 7));
		add(lblNome, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.BORDER_SPACING);

		nome = new Edit();
		nome.setMaxLength(50);
		nome.captionColor = Colors.PRIMARY;
		nome.setForeColor(Colors.TEXT_PRIMARY);
		nome.setBackColor(Colors.INPUT_BACKGROUND);
		add(nome, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING / 2,
				FILL - MaterialConstants.BORDER_SPACING, MaterialConstants.EDIT_HEIGHT_NO_CAPTION);

		lblTelefone = new Label("Telefone *");
		lblTelefone.setFont(Fonts.latoMediumDefaultSize);
		lblTelefone.setForeColor(Colors.PRIMARY);
		lblTelefone.setFont(Font.getFont(true, lblTelefone.getFont().size + 7));
		add(lblTelefone, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING);

		telefone = new Edit("(99) 99999-9999");
		telefone.setMode(Edit.NORMAL, true);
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
		email.setMaxLength(35);
		email.captionColor = Colors.PRIMARY;
		email.setForeColor(Colors.TEXT_PRIMARY);
		add(email, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING / 2,
				FILL - MaterialConstants.BORDER_SPACING, MaterialConstants.EDIT_HEIGHT_NO_CAPTION);

		lblTipoPessoa = new Label("Tipo de Pessoa");
		lblTipoPessoa.setFont(Fonts.latoMediumDefaultSize);
		lblTipoPessoa.setForeColor(Colors.PRIMARY);
		lblTipoPessoa.setFont(Font.getFont(true, lblTipoPessoa.getFont().size + 7));
		add(lblTipoPessoa, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING * 2);

		ComboBox.usePopupMenu = false;
		String[] tiposDePessoa = { "FISICA", "JURIDICA" };
		tipoPessoa = new ComboBox(tiposDePessoa);
		tipoPessoa.setSelectedIndex(0); // Começa em FISICA
		tipoPessoa.setBackForeColors(Colors.SURFACE, Colors.PRIMARY);
		tipoPessoa.captionColor = Colors.PRIMARY;
		tipoPessoa.setFont(Font.getFont(true, tipoPessoa.getFont().size + 1));
		add(tipoPessoa, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING / 2,
				FILL - MaterialConstants.BORDER_SPACING, MaterialConstants.EDIT_HEIGHT);

		lblCpfCnpj = new Label("CPF/CNPJ *");
		lblCpfCnpj.setFont(Fonts.latoMediumDefaultSize);
		lblCpfCnpj.setForeColor(Colors.PRIMARY);
		lblCpfCnpj.setFont(Font.getFont(true, lblCpfCnpj.getFont().size + 7));
		add(lblCpfCnpj, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING * 2);

		cpfCnpj = new Edit("999.999.999-99");
		cpfCnpj.setValidChars(Edit.numbersSet);
		cpfCnpj.setMaxLength(11);
		cpfCnpj.captionColor = Colors.PRIMARY;
		cpfCnpj.setForeColor(Colors.TEXT_PRIMARY);
		add(cpfCnpj, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING / 2,
				FILL - MaterialConstants.BORDER_SPACING, MaterialConstants.EDIT_HEIGHT_NO_CAPTION, lblCpfCnpj);

		tipoPessoa.addPressListener((c) -> {
			String selecionado = tipoPessoa.getSelectedItem().toString();

			if (cpfCnpj != null) {
				remove(cpfCnpj);
			}

			if (selecionado.equals("FISICA")) {
				cpfCnpj = new Edit("999.999.999-99");
				cpfCnpj.setMaxLength(11);
			} else if (selecionado.equals("JURIDICA")) {
				cpfCnpj = new Edit("99.999.999/9999-99");
				cpfCnpj.setMaxLength(14);
			}

			cpfCnpj.setValidChars(Edit.numbersSet);
			cpfCnpj.captionColor = Colors.PRIMARY;
			cpfCnpj.setForeColor(Colors.TEXT_PRIMARY);
			add(cpfCnpj, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING / 2,
					FILL - MaterialConstants.BORDER_SPACING, MaterialConstants.EDIT_HEIGHT_NO_CAPTION, lblCpfCnpj);
			reposition();
		});

		btnCadastrar = new Button("Cadastrar");
		btnCadastrar.setBackForeColors(Colors.PRIMARY, Colors.WHITE);
		btnCadastrar.setFont(Fonts.latoBoldPlus2);
		btnCadastrar.setFont(Font.getFont(true, btnCadastrar.getFont().size + 7));
		add(btnCadastrar, LEFT + MaterialConstants.BORDER_SPACING, BOTTOM - MaterialConstants.BORDER_SPACING,
				FILL - MaterialConstants.BORDER_SPACING, MaterialConstants.EDIT_HEIGHT);

		btnCadastrar.addPressListener(e -> {
			if (!Validador.validarCampos(nome.getText().trim(), telefone.getTextWithoutMask(), email.getText(),
					cpfCnpj.getTextWithoutMask(), tipoPessoa.getSelectedItem().toString())) {
				return;
			}

			Cliente cliente = new Cliente();
			cliente.setNome(nome.getText().trim());
			cliente.setTelefone(telefone.getTextWithoutMask());

			if (email.getText().trim().isEmpty()) {
				cliente.setEmail(null);
			} else {
				cliente.setEmail(email.getText());
			}

			cliente.setTipoPessoa(TipoPessoa.valueOf(tipoPessoa.getSelectedItem().toString()));
			cliente.setCpfCnpj(cpfCnpj.getTextWithoutMask());
			cliente.setStatus(StatusCliente.NOVO);
			tentarInserir(cliente);
		});
	}

	private void tentarInserir(Cliente cliente) {
		try {
			ClienteService clienteService = new ClienteService();
			clienteService.inserir(cliente);

			MessageBoxHelper.mostrarSucesso("Sucesso!", "Cliente " + cliente.getNome() + " cadastrado!");

			nome.setText("");
			telefone.setText("");
			email.setText("");
			cpfCnpj.setText("");
			tipoPessoa.setSelectedIndex(0);
		} catch (SQLException ee) {
			if (ee.getMessage().contains("UNIQUE")) {
				MessageBoxHelper.mostrarErro("Erro", "CPF/CNPJ já cadastrado!");
			} else {
				MessageBoxHelper.mostrarExcecao(ee, true);
			}

		} catch (Exception ee) {
			MessageBoxHelper.mostrarExcecao(ee, true);
		}
	}

}
