package fileCreatorsHalak;

import java.io.IOException;

public class ConcreteCreatorB extends ReaderCreatorHalak{

	@Override
	public ReaderProductHalak factoryMethod() throws IOException {
	    return new ConcreteProductB();
	}

}
