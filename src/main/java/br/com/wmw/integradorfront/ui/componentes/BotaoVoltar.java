package br.com.wmw.integradorfront.ui.componentes;

import br.com.wmw.integradorfront.util.Images;
import totalcross.ui.Container;
import totalcross.ui.ImageControl;
import totalcross.ui.MainWindow;
import totalcross.ui.event.Event;
import totalcross.ui.event.PenEvent;

public class BotaoVoltar extends ImageControl {
	private Container telaAnterior;

	public BotaoVoltar(Container tela) {
		super(Images.setaVoltar);
		this.telaAnterior = tela;
	}

	@Override
	public void onEvent(Event e) {
		if (e.type == PenEvent.PEN_UP) {
			MainWindow.getMainWindow().swap(telaAnterior);
		}
	}
}
