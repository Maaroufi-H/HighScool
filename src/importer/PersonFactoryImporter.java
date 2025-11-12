package importer;

import java.io.FileNotFoundException;

public abstract class PersonFactoryImporter {

	
	
	
	public static IPersonImporter  make(String filename) throws FileNotFoundException
	{
	
		if(filename.endsWith(".csv"))
			return new CsvPersonImporter(filename);
		if(filename.endsWith(".map"))
			return new MapPersonImporter(filename);
		
		
		return null;
	}

	
	
	
	
	
	
	
}
