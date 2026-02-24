package br.com.wmw.integradorfront.ui.cliente;

import java.util.List;

import br.com.wmw.integradorfront.service.ResultadoSincronizacao;
import br.com.wmw.integradorfront.service.SincronizacaoService;
import br.com.wmw.integradorfront.ui.HomeScreen;
import br.com.wmw.integradorfront.ui.componentes.BotaoVoltar;
import br.com.wmw.integradorfront.ui.componentes.Header;
import br.com.wmw.integradorfront.util.Colors;
import br.com.wmw.integradorfront.util.Fonts;
import br.com.wmw.integradorfront.util.MaterialConstants;
import br.com.wmw.integradorfront.util.MessageBoxHelper;
import totalcross.ui.Button;
import totalcross.ui.Container;
import totalcross.ui.Label;
import totalcross.ui.MainWindow;
import totalcross.ui.ProgressBar;
import totalcross.ui.font.Font;

public class SincronizacaoScreen extends Container {

	private Container containerStatus;
	private Container containerUpload;
	private Container containerDownload;

	private Label lblStatus;
	private ProgressBar progressBar;

	private Label lblEnviados;
	private Label lblAtualizados;
	private Label lblDeletados;
	private Label lblBaixados;
	private Label lblDeletadosLocal;
	private Label lblAtualizadosLocal;

	private Button btnSincronizar;

	public void initUI() {
		this.setBackColor(Colors.BACKGROUND);
		new Header(new BotaoVoltar(new HomeScreen()), "Sincronização de Dados").mostrar(this);

		criarContainerStatus();
		criarContainersEstatisticas();
		criarBotaoSincronizar();
	}

	private void criarContainerStatus() {
		containerStatus = new Container();
		containerStatus.setBackColor(Colors.SURFACE);
		containerStatus.setBorderStyle(BORDER_ROUNDED);
		containerStatus.borderColor = Colors.SURFACE;
		add(containerStatus, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING * 2,
				FILL - MaterialConstants.BORDER_SPACING, DP + 100);

		lblStatus = new Label("Aguardando sincronização", CENTER);
		lblStatus.setFont(Fonts.latoBoldPlus2);
		lblStatus.setFont(Font.getFont(true, lblStatus.getFont().size + 5));
		lblStatus.setForeColor(Colors.PRIMARY);
		containerStatus.add(lblStatus, CENTER, TOP + MaterialConstants.COMPONENT_SPACING, PARENTSIZE + 80, PREFERRED);

		progressBar = new ProgressBar();
		progressBar.max = 100;
		progressBar.setValue(0);
		progressBar.drawText = true;
		progressBar.textColor = Colors.BLACK;
		progressBar.setForeColor(Colors.PRIMARY_LIGHT);
		progressBar.setBackColor(Colors.WHITE);
		containerStatus.add(progressBar, LEFT + MaterialConstants.COMPONENT_SPACING,
				AFTER + MaterialConstants.COMPONENT_SPACING, FILL - MaterialConstants.COMPONENT_SPACING, DP + 30);
	}

	private void criarContainersEstatisticas() {
		int cardWidth = (this.getWidth() - (MaterialConstants.BORDER_SPACING * 3)) / 2;
		int cardHeight = DP + 180;

		containerUpload = new Container();
		containerUpload.setBackColor(Colors.SURFACE);
		containerUpload.setBorderStyle(BORDER_ROUNDED);
		containerUpload.borderColor = Colors.SURFACE;
		add(containerUpload, LEFT + MaterialConstants.BORDER_SPACING, AFTER + MaterialConstants.COMPONENT_SPACING * 2,
				cardWidth, cardHeight);

		Label lblTituloUpload = new Label("ENVIO", CENTER);
		lblTituloUpload.setFont(Fonts.latoBoldPlus1);
		lblTituloUpload.setFont(Font.getFont(true, lblTituloUpload.getFont().size + 3));
		lblTituloUpload.setForeColor(Colors.PRIMARY);
		containerUpload.add(lblTituloUpload, CENTER, TOP + MaterialConstants.COMPONENT_SPACING);

		lblEnviados = new Label("Enviados: 0");
		lblEnviados.setFont(Fonts.latoBoldDefaultSize);
		lblEnviados.setFont(Font.getFont(true, lblEnviados.getFont().size + 3));
		containerUpload.add(lblEnviados, LEFT + MaterialConstants.COMPONENT_SPACING,
				AFTER + MaterialConstants.COMPONENT_SPACING * 2, PARENTSIZE + 80, PREFERRED);

		lblAtualizados = new Label("Atualizados: 0");
		lblAtualizados.setFont(Fonts.latoBoldDefaultSize);
		lblAtualizados.setFont(Font.getFont(true, lblAtualizados.getFont().size + 3));
		containerUpload.add(lblAtualizados, LEFT + MaterialConstants.COMPONENT_SPACING,
				AFTER + MaterialConstants.COMPONENT_SPACING, PARENTSIZE + 80, PREFERRED);

		lblDeletados = new Label("Deletados: 0");
		lblDeletados.setFont(Fonts.latoBoldDefaultSize);
		lblDeletados.setFont(Font.getFont(true, lblDeletados.getFont().size + 3));
		containerUpload.add(lblDeletados, LEFT + MaterialConstants.COMPONENT_SPACING,
				AFTER + MaterialConstants.COMPONENT_SPACING, PARENTSIZE + 80, PREFERRED);

		containerDownload = new Container();
		containerDownload.setBackColor(Colors.SURFACE);
		containerDownload.setBorderStyle(BORDER_ROUNDED);
		containerDownload.borderColor = Colors.SURFACE;
		add(containerDownload, AFTER + MaterialConstants.BORDER_SPACING, SAME, cardWidth, cardHeight);

		Label lblTituloDownload = new Label("RECEBIMENTO", CENTER);
		lblTituloDownload.setFont(Fonts.latoBoldPlus1);
		lblTituloDownload.setFont(Font.getFont(true, lblTituloDownload.getFont().size + 3));
		lblTituloDownload.setForeColor(Colors.PRIMARY);
		containerDownload.add(lblTituloDownload, CENTER, TOP + MaterialConstants.COMPONENT_SPACING);

		lblBaixados = new Label("Baixados: 0");
		lblBaixados.setFont(Fonts.latoBoldDefaultSize);
		lblBaixados.setFont(Font.getFont(true, lblBaixados.getFont().size + 3));
		containerDownload.add(lblBaixados, LEFT + MaterialConstants.COMPONENT_SPACING,
				AFTER + MaterialConstants.COMPONENT_SPACING * 2, PARENTSIZE + 80, PREFERRED);

		lblAtualizadosLocal = new Label("Atualizados: 0");
		lblAtualizadosLocal.setFont(Fonts.latoBoldDefaultSize);
		lblAtualizadosLocal.setFont(Font.getFont(true, lblAtualizadosLocal.getFont().size + 3));
		containerDownload.add(lblAtualizadosLocal, LEFT + MaterialConstants.COMPONENT_SPACING,
				AFTER + MaterialConstants.COMPONENT_SPACING, PARENTSIZE + 80, PREFERRED);

		lblDeletadosLocal = new Label("Deletados: 0");
		lblDeletadosLocal.setFont(Fonts.latoBoldDefaultSize);
		lblDeletadosLocal.setFont(Font.getFont(true, lblDeletadosLocal.getFont().size + 3));
		containerDownload.add(lblDeletadosLocal, LEFT + MaterialConstants.COMPONENT_SPACING,
				AFTER + MaterialConstants.COMPONENT_SPACING, PARENTSIZE + 80, PREFERRED);
	}

	private void criarBotaoSincronizar() {
		btnSincronizar = new Button("Sincronizar");
		btnSincronizar.setBackColor(Colors.PRIMARY);
		btnSincronizar.setForeColor(Colors.WHITE);
		btnSincronizar.setFont(Fonts.latoBoldPlus2);
		btnSincronizar.setFont(Font.getFont(true, btnSincronizar.getFont().size + 7));
		add(btnSincronizar, CENTER, AFTER + MaterialConstants.COMPONENT_SPACING * 3, PARENTSIZE + 80,
				MaterialConstants.EDIT_HEIGHT);

		btnSincronizar.addPressListener((event) -> {
			executarFluxoSincronizacao();
		});
	}

	private void executarFluxoSincronizacao() {
		btnSincronizar.setEnabled(false);
		progressBar.setValue(0);
		lblStatus.setText("Iniciando sincronização...");
		repaintNow();

		new Thread() {
			public void run() {
				try {
					progressBar.setValue(25);
					lblStatus.setText("Enviando dados...");
					MainWindow.getMainWindow().repaintNow();

					SincronizacaoService service = new SincronizacaoService();
					ResultadoSincronizacao resultado = service.sincronizar();

					progressBar.setValue(75);
					lblStatus.setText("Recebendo dados...");
					MainWindow.getMainWindow().repaintNow();

					// Delay para dar tempo de ver o progresso
					try {
						Thread.sleep(300);
					} catch (Exception e) {
					}

					progressBar.setValue(100);
					finalizarInterface(resultado);

				} catch (Exception ex) {
					progressBar.setValue(0);
					lblStatus.setText("Erro na sincronização");
					btnSincronizar.setEnabled(true);
					MainWindow.getMainWindow().repaintNow();
					totalcross.sys.Vm.debug("Erro crítico: " + ex.getMessage());
				}
			}
		}.start();
	}

	private void finalizarInterface(ResultadoSincronizacao res) {
		lblEnviados.setText("Enviados: " + res.enviados);
		lblAtualizados.setText("Atualizados: " + res.atualizados);
		lblDeletados.setText("Deletados: " + res.deletados);

		lblBaixados.setText("Baixados: " + res.baixados);
		lblAtualizadosLocal.setText("Atualizados: " + res.atualizadoNoApp);
		lblDeletadosLocal.setText("Deletados: " + res.removidosDoServidor);

		if (res.semConexao) {
			lblStatus.setText("Falha: sem conexão com servidor");
			progressBar.setValue(0);
		} else if (!res.erros.isEmpty()) {
			lblStatus.setText("Concluído com " + res.erros.size() + " erro(s)");
			mostrarDialogoErros(res.erros);
		} else {
			lblStatus.setText("Sincronização concluída com sucesso!");
		}

		btnSincronizar.setEnabled(true);
		MainWindow.getMainWindow().repaintNow();
	}

	private void mostrarDialogoErros(List<String> erros) {
		StringBuilder msg = new StringBuilder("");
		for (int i = 0; i < erros.size(); i++) {
			msg.append(i + 1).append(". ").append(erros.get(i)).append("\n");
		}
		MessageBoxHelper.mostrarErro("Erros na Sincronização", msg.toString());
	}

}
