package br.com.wmw.integradorfront.util;

import totalcross.io.IOException;
import totalcross.ui.image.Image;
import totalcross.ui.image.ImageException;

public class Images {
	private Images() {
	}

	public static Image logoProjeto, setaVoltar, iconeCadastro, iconeListar, iconeSync, iconeBusca;

	public static void loadImages(int fmH) {
		try {
			logoProjeto = new Image("images/logoprojeto.png");
			setaVoltar = new Image("images/arrow_back_35dp_000000.png");
			iconeCadastro = new Image("images/person_add_alt_80dp_FFFFFF.png");
			iconeListar = new Image("images/people_alt_80dp_FFFFFF.png");
			iconeSync = new Image("images/cloud_sync_80dp_FFFFFF.png");
			iconeBusca = new Image("images/search_35dp_FFFFFF.png");
		} catch (ImageException | IOException e) {
			e.printStackTrace();
		}
	}
}
