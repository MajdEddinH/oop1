package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import fileCreatorsHalak.ConcreteCreatorA;
import fileCreatorsHalak.ConcreteCreatorB;
import fileCreatorsHalak.ReaderCreatorHalak;
import fileCreatorsHalak.ReaderProductHalak;

public class HaushaltsroboterModel {
    private Haushaltsroboter haushaltsroboter;

	public Haushaltsroboter getHaushaltsroboter() {
		return haushaltsroboter;
	}

	public void setHaushaltsroboter(Haushaltsroboter haushaltsroboter) {
		this.haushaltsroboter = haushaltsroboter;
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

    }      				


    
	public void schreibeHaushaltsroboterInCsvDatei() throws IOException {
			BufferedWriter aus 
				= new BufferedWriter(new FileWriter("HaushaltsroboterAusgabe.csv", true));
			aus.write(haushaltsroboter.gibHaushaltsroboterZurueck(';'));
			aus.close();
		
	}
    
}
