package fileCreatorsHalak;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import business.Haushaltsroboter;

public class ConcreteProductA extends ReaderProductHalak{
	
	
	private BufferedReader ein;
	public ConcreteProductA() throws IOException {
		ein = new BufferedReader(new FileReader("Haushaltsroboter.csv"));

	}

	@Override
	public String[] leseAusDatei() throws IOException {
	    String[] ergebnisZeile = new String[5] ;
	    String zeile = this.ein.readLine();
	    int i=0;
	    while (i< ergebnisZeile.length) {
	    	ergebnisZeile[i] = zeile;
	    	zeile = this.ein.readLine();
	    }
	    return ergebnisZeile;
	}

	@Override
	public void schliesseDatei() throws IOException {
	    this.ein.close();
		
	}
	
}
