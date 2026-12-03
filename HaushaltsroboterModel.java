package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;

import fileCreatorsHalak.ConcreteCreatorA;
import fileCreatorsHalak.ConcreteCreatorB;
import fileCreatorsHalak.ReaderCreatorHalak;
import fileCreatorsHalak.ReaderProductHalak;
import ownUtil.Observable;
import ownUtil.Observer;

public class HaushaltsroboterModel implements Observable{
	private static HaushaltsroboterModel theInstance = null;
    private Haushaltsroboter haushaltsroboter;
    private Vector<Observer> observers = new Vector<Observer>();
    
    private HaushaltsroboterModel() {
    }
    
    public static HaushaltsroboterModel getInstance() {
        if (theInstance == null) {
            theInstance = new HaushaltsroboterModel();
        }
        return theInstance;
    }
    
	public Haushaltsroboter getHaushaltsroboter() {
		return haushaltsroboter;
	}

	public void setHaushaltsroboter(Haushaltsroboter haushaltsroboter) {
		this.haushaltsroboter = haushaltsroboter;
		notifyObservers();
	}

    public void leseAusDatei(String typ) throws IOException{
	    ReaderCreatorHalak creator = null;
	    
    	if("csv".equals(typ)){
    		creator = new ConcreteCreatorA();
    		
    	}else if("txt".equals(typ)) {
    		creator = new ConcreteCreatorB();
    	}    		
    	
    	ReaderProductHalak reader = creator.factoryMethod();

      	String[] zeile = reader.leseAusDatei();
      	this.haushaltsroboter = new Haushaltsroboter(zeile[0], 
      		Float.parseFloat(zeile[1]), 
      		zeile[2], 
      		zeile[3], 
      		zeile[4].split("_"));      	  		
      	reader.schliesseDatei();
      	notifyObservers();
    }      				


    
	public void schreibeHaushaltsroboterInCsvDatei() throws IOException {
			BufferedWriter aus 
				= new BufferedWriter(new FileWriter("HaushaltsroboterAusgabe.csv", true));
			aus.write(haushaltsroboter.gibHaushaltsroboterZurueck(';'));
			aus.close();
		
	}

	@Override
	public void addObserver(Observer obs) {
		this.observers.addElement(obs);
	}

	@Override
	public void removeObserver(Observer obs) {
		this.observers.removeElement(obs);
	}

	@Override
	public void notifyObservers() {
		for (Observer obs : this.observers) {
			obs.update();
		}		
	}
    
}
