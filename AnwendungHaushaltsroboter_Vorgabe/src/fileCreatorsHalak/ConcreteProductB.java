package fileCreatorsHalak;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteProductB extends ReaderProductHalak{

	
	private BufferedReader ein;
	public ConcreteProductB() throws IOException {
		ein = new BufferedReader(new FileReader("Haushaltsroboter.txt"));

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
