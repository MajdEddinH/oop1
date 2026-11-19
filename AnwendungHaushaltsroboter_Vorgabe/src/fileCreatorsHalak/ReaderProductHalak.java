package fileCreatorsHalak;

import java.io.IOException;

public abstract class ReaderProductHalak {
	public abstract String[] leseAusDatei() throws IOException;
	public abstract void schliesseDatei() throws IOException;
}
