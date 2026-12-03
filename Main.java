package main;

import gui.guiHaushaltsroboter.HaushaltsroboterControl;
import gui.guiStaedtischeEinrichtungen.StaedtischeEinrichtungenControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new HaushaltsroboterControl(primaryStage);
		Stage StaedtischeEinrichtungenStage = new Stage();
		new StaedtischeEinrichtungenControl(StaedtischeEinrichtungenStage);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
