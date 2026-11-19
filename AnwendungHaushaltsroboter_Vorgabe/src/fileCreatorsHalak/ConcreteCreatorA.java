package fileCreatorsHalak;

import java.io.IOException;

public class ConcreteCreatorA extends ReaderCreatorHalak{

	@Override
	public ReaderProductHalak factoryMethod() throws IOException {
	    return new ConcreteProductA();

	}

}
