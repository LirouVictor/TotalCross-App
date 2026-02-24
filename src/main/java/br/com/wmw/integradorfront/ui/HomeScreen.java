package br.com.wmw.integradorfront.ui;

import java.sql.SQLException;

import br.com.wmw.integradorfront.service.ClienteService;
import br.com.wmw.integradorfront.service.SincronizacaoService;
import br.com.wmw.integradorfront.ui.cliente.CadastroClienteScreen;
import br.com.wmw.integradorfront.ui.cliente.ListaClientesScreen;
import br.com.wmw.integradorfront.ui.cliente.SincronizacaoScreen;
import br.com.wmw.integradorfront.ui.componentes.Card;
import br.com.wmw.integradorfront.util.Colors;
import br.com.wmw.integradorfront.util.Fonts;
import br.com.wmw.integradorfront.util.Images;
import br.com.wmw.integradorfront.util.MaterialConstants;
import totalcross.ui.Container;
import totalcross.ui.ImageControl;
import totalcross.ui.Label;
import totalcross.ui.font.Font;

public class HomeScreen extends Container {

	private Card cardCadastrar, cardListar, cardSincronizar;
	private Container header, footer;
	private int totalClientes = 0;
	private int naoSincronizados = 0;
	private String dataUltimaSync;

	public HomeScreen() {
	}

	@Override
	public void initUI() {
		this.setBackColor(Colors.BACKGROUND);

		carregarContadores();

		criarHeader();
		criarCards();
		criarFooter();
	}

	private void carregarContadores() {
		try {
			ClienteService clienteService = new ClienteService();
			SincronizacaoService syncService = new SincronizacaoService();
			totalClientes = clienteService.contarTodos();
			naoSincronizados = clienteService.contarNaoSincronizados();
			dataUltimaSync = syncService.dataUltimaSync();
		} catch (SQLException e) {
			totalClientes = 0;
			naoSincronizados = 0;
			totalcross.sys.Vm.debug("Erro ao carregar contadores: " + e.getMessage());
		}
	}

	private void criarHeader() {
		header = new Container();
		header.setBackColor(Colors.SURFACE);
		add(header, LEFT, TOP, FILL, DP + 120);

		ImageControl logo = new ImageControl(Images.logoProjeto);
		logo.scaleToFit = true;
		logo.centerImage = true;
		logo.transparentBackground = true;
		header.add(logo, CENTER, TOP + MaterialConstants.COMPONENT_SPACING, DP + 75, DP + 75);

		Label lblTitulo = new Label("Gerenciamento de Clientes", CENTER);
		lblTitulo.setFont(Fonts.latoBoldPlus4);
		lblTitulo.setForeColor(Colors.PRIMARY);
		lblTitulo.setFont(Font.getFont(true, lblTitulo.getFont().size + 7));
		header.add(lblTitulo, CENTER, AFTER);
	}

	private void criarCards() {
		int cardWidth = (this.getWidth() - (MaterialConstants.COMPONENT_SPACING * 3)) / 2;
		int cardHeight = cardWidth;

		// Posição Y onde começam os cards (depois do header)
		int startY = header.getY() + header.getHeight() + MaterialConstants.BORDER_SPACING;

		cardCadastrar = new Card(Images.iconeCadastro, "Adicionar Cliente", new CadastroClienteScreen());
		add(cardCadastrar, MaterialConstants.COMPONENT_SPACING, startY, cardWidth, cardHeight);

		cardListar = new Card(Images.iconeListar, "Listar Clientes", new ListaClientesScreen());
		add(cardListar, AFTER + MaterialConstants.COMPONENT_SPACING, SAME, cardWidth, cardHeight);

		if (totalClientes > 0) {
			Container badgeListar = criarBadge(totalClientes + "");
			cardListar.add(badgeListar, RIGHT - 5, TOP + 5, DP + 40, DP + 25);
		}

		cardSincronizar = new Card(Images.iconeSync, "Sincronizar Dados", new SincronizacaoScreen());
		add(cardSincronizar, CENTER, AFTER + MaterialConstants.COMPONENT_SPACING,
				cardWidth, cardHeight);
		
		if (naoSincronizados > 0) {
			Container badgeSync = criarBadge(naoSincronizados + "");
			cardSincronizar.add(badgeSync, RIGHT - 5, TOP + 5, DP + 40, DP + 25);
		}
	}

	private Container criarBadge(String texto) {
		Container badge = new Container();
		badge.setBackColor(Colors.ERROR);
		badge.setBorderStyle(BORDER_ROUNDED);
		badge.borderColor = Colors.ERROR;

		// Configurar tamanho fixo (circular)
		badge.setRect(0, 0, DP + 40, DP + 25);

		Label lblNumero = new Label(texto, CENTER);
		lblNumero.setFont(Fonts.latoMediumMinus2);
		lblNumero.setForeColor(Colors.TEXT_ON_DARK);
		lblNumero.setFont(Font.getFont(true, lblNumero.getFont().size + 7));
		badge.add(lblNumero, CENTER, CENTER);
		return badge;
	}

	private void criarFooter() {
		footer = new Container();
		footer.setBackColor(Colors.SURFACE);
		add(footer, LEFT, BOTTOM, FILL, DP + 70);

		Label lblUltimaSync = new Label("Última sync: " + dataUltimaSync, CENTER);
		lblUltimaSync.setFont(Fonts.latoLightMinus1);
		lblUltimaSync.setForeColor(Colors.TEXT_SECONDARY);
		lblUltimaSync.setFont(Font.getFont(true, lblUltimaSync.getFont().size + 7));
		footer.add(lblUltimaSync, CENTER, CENTER - MaterialConstants.COMPONENT_SPACING);

		Label lblVersao = new Label("Versão 1.0.0", CENTER);
		lblVersao.setFont(Fonts.latoLightMinus2);
		lblVersao.setForeColor(Colors.TEXT_DISABLED);
		lblVersao.setFont(Font.getFont(true, lblVersao.getFont().size + 5));
		footer.add(lblVersao, CENTER, AFTER + MaterialConstants.COMPONENT_SPACING / 2);
	}
}
