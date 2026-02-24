package br.com.wmw.integradorfront.ui.componentes;

import br.com.wmw.integradorfront.util.Colors;
import br.com.wmw.integradorfront.util.Fonts;
import br.com.wmw.integradorfront.util.MaterialConstants;
import totalcross.ui.Container;
import totalcross.ui.ImageControl;
import totalcross.ui.Label;
import totalcross.ui.MainWindow;
import totalcross.ui.Window;
import totalcross.ui.event.Event;
import totalcross.ui.event.PenEvent;
import totalcross.ui.font.Font;
import totalcross.ui.image.Image;

public class Card extends Container {
	private Image img;
	private Label labelTela;
	private String txt;
	private ImageControl icon;
	private Container tela;

	public Card(Image img, String txt, Container tela) {
		this.img = img;
		this.txt = txt;
		this.tela = tela;
	}

	public void initUI() {
		this.setBorderStyle(BORDER_ROUNDED);
		this.setBackColor(Colors.PRIMARY);
		this.borderColor = Colors.BACKGROUND;

		icon = new ImageControl(img);
		icon.transparentBackground = true;
		icon.centerImage = true;
		icon.scaleToFit = true;
		add(icon, CENTER, CENTER - MaterialConstants.COMPONENT_SPACING);

		labelTela = new Label(txt);
		labelTela.transparentBackground = true;
		labelTela.setFont(Fonts.latoMediumMinus2);
		labelTela.setForeColor(Colors.WHITE);
		labelTela.setFont(Font.getFont(true, labelTela.getFont().size + MaterialConstants.COMPONENT_SPACING));
		add(labelTela, CENTER, BOTTOM - MaterialConstants.BORDER_SPACING);
	}

	public void onEvent(Event e) {
		switch (e.type) {
		case PenEvent.PEN_DOWN:
			setBackColor(Colors.PRIMARY_LIGHT);
			Window.needsPaint = true; // Força a tela a redesenhar para mostrar a cor correspondente. 
			break;
		case PenEvent.PEN_UP:
			setBackColor(Colors.PRIMARY);
			Window.needsPaint = true;
			MainWindow.getMainWindow().swap(tela);
			break;
		}
	}

}
