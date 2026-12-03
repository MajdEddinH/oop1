package gui.guiStaedtischeEinrichtungen;

import business.HaushaltsroboterModel;
import gui.guiHaushaltsroboter.HaushaltsroboterControl;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ownUtil.MeldungsfensterAnzeiger;

public class StaedtischeEinrichtungenView {
	
	private StaedtischeEinrichtungenControl control;
	private HaushaltsroboterModel model;
	
	public StaedtischeEinrichtungenView(StaedtischeEinrichtungenControl control,
			HaushaltsroboterModel model, Stage primaryStage) {
			this.model = model;
			this.control = control;
			Scene scene = new Scene(this.pane, 700, 340);
			primaryStage.setScene(scene);
			primaryStage.setTitle("Verwaltung von städtischen Einrichtungen");
			primaryStage.show();
			this.initKomponenten();
			this.initListener();
	}
	
	private Pane pane     					= new  Pane();
    private Label lblAnzeige   	 	    	= new Label("Anzeige");
    private TextArea txtAnzeige  			= new TextArea();
	private Button btnAnzeige 		 		= new Button("Anzeige");
    
    public TextArea getTxtAnzeige() {
		return txtAnzeige;
	}
    
    private void initListener() {
	    btnAnzeige.setOnAction(new EventHandler<ActionEvent>() {
	    	@Override
	        public void handle(ActionEvent e) {
	            control.zeigeHaushaltsroboterAn();
	        } 
   	    });
	}
    private void initKomponenten(){
       	// Labels
     	Font font = new Font("Arial", 24); 
    	lblAnzeige.setLayoutX(400);
    	lblAnzeige.setLayoutY(40);
      	lblAnzeige.setFont(font);
       	lblAnzeige.setStyle("-fx-font-weight: bold;"); 
   	
       	pane.getChildren().addAll(lblAnzeige);
    
        // Textbereich	
        txtAnzeige.setEditable(false);
     	txtAnzeige.setLayoutX(400);
    	txtAnzeige.setLayoutY(90);
     	txtAnzeige.setPrefWidth(270);
    	txtAnzeige.setPrefHeight(185);
       	pane.getChildren().add(txtAnzeige); 
       	
        // Buttons
        btnAnzeige.setLayoutX(400);
        btnAnzeige.setLayoutY(290);
        pane.getChildren().addAll(btnAnzeige); 
        
   }
    
    void zeigeInformationsfensterAn(String meldung){
    	new MeldungsfensterAnzeiger(AlertType.INFORMATION,
    		"Information", meldung).zeigeMeldungsfensterAn();
    }	
    



}
