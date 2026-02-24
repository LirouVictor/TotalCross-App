package br.com.wmw.integradorfront.ui;

import br.com.wmw.integradorfront.util.Images;
import totalcross.ui.ImageControl;
import totalcross.ui.Window;
import totalcross.ui.anim.ControlAnimation;
import totalcross.ui.anim.FadeAnimation;
import totalcross.ui.gfx.Color;

public class SplashScreen extends Window {

	public SplashScreen() {

	}

	protected void onPopup() {
		Images.loadImages(fmH);

		ImageControl logo;
		this.setBackColor(Color.WHITE);

		logo = new ImageControl(Images.logoProjeto);
		logo.scaleToFit = true;
		logo.centerImage = true;
		add(logo, CENTER, CENTER, PARENTSIZE + 50, PARENTSIZE + 50);

		FadeAnimation.create(logo, true, null, 1500)
				.then(FadeAnimation.create(logo, false, this::onAnimationFinished, 1500)).start();
	}

	public void onAnimationFinished(ControlAnimation anim) {
		this.unpop();
	}

}
