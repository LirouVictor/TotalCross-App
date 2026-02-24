package br.com.wmw.integradorfront;

import br.com.wmw.integradorfront.ui.HomeScreen;
import br.com.wmw.integradorfront.ui.SplashScreen;
import totalcross.sys.Settings;
import totalcross.ui.MainWindow;

public class FrontIntegradorMainWindow extends MainWindow {
    
    public FrontIntegradorMainWindow() {
        setUIStyle(Settings.MATERIAL_UI);

		// Configurações
		Settings.showUIErrors = true; // Mostra erros de UI durante desenvolvimento
    }

    @Override
    public void initUI() {
		SplashScreen sp;
		HomeScreen home = new HomeScreen();
		sp = new SplashScreen();
		sp.popupNonBlocking();
		swap(home);
    }
}
