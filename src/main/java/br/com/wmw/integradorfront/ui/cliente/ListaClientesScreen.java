package br.com.wmw.integradorfront.ui.cliente;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.wmw.integradorfront.model.Cliente;
import br.com.wmw.integradorfront.service.ClienteService;
import br.com.wmw.integradorfront.ui.HomeScreen;
import br.com.wmw.integradorfront.ui.componentes.BotaoVoltar;
import br.com.wmw.integradorfront.ui.componentes.ClienteItem;
import br.com.wmw.integradorfront.ui.componentes.Header;
import br.com.wmw.integradorfront.util.Colors;
import br.com.wmw.integradorfront.util.Fonts;
import br.com.wmw.integradorfront.util.Images;
import br.com.wmw.integradorfront.util.MaterialConstants;
import br.com.wmw.integradorfront.util.MessageBoxHelper;
import totalcross.sys.SpecialKeys;
import totalcross.ui.Button;
import totalcross.ui.Container;
import totalcross.ui.Edit;
import totalcross.ui.ScrollContainer;
import totalcross.ui.event.KeyEvent;
import totalcross.ui.event.KeyListener;

public class ListaClientesScreen extends ScrollContainer {
	private Edit campoBusca;
	private ScrollContainer scroll;
	private Button btnBuscar;
	private List<Cliente> todosClientes;

	public void initUI() {
		this.setBackColor(Colors.BACKGROUND);
		new Header(new BotaoVoltar(new HomeScreen()), "Lista de Clientes").mostrar(this);

		Container barraDeBusca = new Container();
		add(barraDeBusca, LEFT, AFTER + MaterialConstants.COMPONENT_SPACING, FILL,
				MaterialConstants.EDIT_HEIGHT + 10);

		btnBuscar = new Button(Images.iconeBusca);
		btnBuscar.setBackForeColors(Colors.PRIMARY, Colors.WHITE);
		btnBuscar.setFont(Fonts.latoBoldDefaultSize);

		campoBusca = new Edit();
		campoBusca.caption = "Buscar por nome";
		campoBusca.captionColor = Colors.PRIMARY;
		campoBusca.setForeColor(Colors.TEXT_PRIMARY);
		barraDeBusca.add(campoBusca, LEFT + MaterialConstants.COMPONENT_SPACING,
				TOP + MaterialConstants.COMPONENT_SPACING,
				FILL - btnBuscar.getPreferredWidth() - 6, FILL);

		barraDeBusca.add(btnBuscar, RIGHT - MaterialConstants.COMPONENT_SPACING, SAME, PREFERRED, FILL);

		btnBuscar.addPressListener((event) -> {
			filtrarClientes();
		});

		scroll = new ScrollContainer(false, true); // horizontal=false, vertical=true
		scroll.transparentBackground = true;
		add(scroll, LEFT, AFTER + MaterialConstants.COMPONENT_SPACING, FILL, FILL);

		carregarClientes();
		configurarBusca();
	}

	private void configurarBusca() {
		campoBusca.addKeyListener(new KeyListener() {
			public void keyPressed(KeyEvent e) {
			}

			public void specialkeyPressed(KeyEvent e) {
				if (e.isActionKey() || e.key == SpecialKeys.TAB) {
					filtrarClientes();
				}
			}

			public void actionkeyPressed(KeyEvent e) {

			}
		});
	}

	private void filtrarClientes() {
		String termo = campoBusca.getText().toLowerCase().trim();

		if (termo.isEmpty()) {
			exibirClientes(todosClientes);
		} else {
			List<Cliente> filtrados = new ArrayList<>();
			for (Cliente c : todosClientes) {
				if (c.getNome().toLowerCase().contains(termo)) {
					filtrados.add(c);
				}
			}
			exibirClientes(filtrados);
		}
	}

	private void carregarClientes() {
		try {
			ClienteService clienteService = new ClienteService();
			todosClientes = clienteService.listar();
			exibirClientes(todosClientes);
		} catch (SQLException e) {
			MessageBoxHelper.mostrarExcecao(e, true);
		}
	}

	private void exibirClientes(List<Cliente> clientes) {
		scroll.removeAll();

		int y = MaterialConstants.COMPONENT_SPACING;
		int alturaItem = MaterialConstants.EDIT_HEIGHT + MaterialConstants.COMPONENT_SPACING;

		for (Cliente cliente : clientes) {
			ClienteItem item = new ClienteItem(cliente);
			scroll.add(item, LEFT, y, FILL,
					alturaItem);
			y += alturaItem + 2;
		}
	}

}
