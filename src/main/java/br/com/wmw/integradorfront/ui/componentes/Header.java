package br.com.wmw.integradorfront.ui.componentes;

import br.com.wmw.integradorfront.util.Colors;
import br.com.wmw.integradorfront.util.MaterialConstants;
import totalcross.ui.Container;
import totalcross.ui.ImageControl;
import totalcross.ui.Label;
import totalcross.ui.font.Font;

public class Header extends Container {
	private ImageControl btnVoltar;
	private String titulo;

	public Header(ImageControl btnVoltar, String titulo) {
		this.btnVoltar = btnVoltar;
		this.titulo = titulo;
	}
	
	@Override
    public void initUI() {
       
        if (btnVoltar != null) {
			add(btnVoltar, LEFT + MaterialConstants.BORDER_SPACING, CENTER);
        }
      
        Label lblTitulo = new Label(titulo);
        lblTitulo.setFont(Font.getFont(true, lblTitulo.getFont().size + MaterialConstants.COMPONENT_SPACING));
		lblTitulo.setForeColor(Colors.PRIMARY);
		add(lblTitulo, CENTER + MaterialConstants.COMPONENT_SPACING, CENTER);
    }

	public void mostrar(Container telaAtual) {
		telaAtual.add(this, LEFT, TOP, FILL, MaterialConstants.EDIT_HEIGHT + 20);
	}

}
