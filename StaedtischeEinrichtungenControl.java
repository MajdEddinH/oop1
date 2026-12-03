package gui.guiStaedtischeEinrichtungen;

import business.HaushaltsroboterModel;
import gui.guiHaushaltsroboter.HaushaltsroboterView;
import javafx.stage.Stage;
import ownUtil.Observer;

public class StaedtischeEinrichtungenControl implements Observer{

	
	private HaushaltsroboterModel model;
	private StaedtischeEinrichtungenView view;

	public StaedtischeEinrichtungenControl(Stage primaryStage) {
		this.model = HaushaltsroboterModel.getInstance();
		this.view = new StaedtischeEinrichtungenView(this, model, primaryStage);
		this.model.addObserver(this);
	}

    public void zeigeHaushaltsroboterAn(){
    	if(model.getHaushaltsroboter() != null){
    		view.getTxtAnzeige().setText(
    			model.getHaushaltsroboter().gibHaushaltsroboterZurueck(' '));
    	}
    	else{
    		view.zeigeInformationsfensterAn("Bisher wurde kein Haushaltsroboter aufgenommen!");
    	}
    }

	@Override
	public void update() {
		zeigeHaushaltsroboterAn();
	}    

}
