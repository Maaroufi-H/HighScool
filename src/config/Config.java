package config;


import java.io.FileNotFoundException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import entities.PersonFactory;
import importer.PersonFactoryImporter;
import school.SchoolFactory;
import view.ILanguageFactory;

public class Config {
	
static Config instance = null;
private Map<String,Object> map = new HashMap<String,Object>();



private Config() {

map.put("lang",ILanguageFactory.make("TemplatePerson") );


try {
	map.put("school",SchoolFactory.make("School1") );
}
catch(ClassNotFoundException e) 
{
e.printStackTrace();

}catch(SQLException h) 
{
h.printStackTrace();
}
try {
	map.put("importer",PersonFactoryImporter.make("list.csv") );
}catch(FileNotFoundException x) 
{
	System.out.println("file non trovato");
}





	
}

public synchronized static Config getConfig()  
{
	
	if (instance ==null)

			instance = new Config();
      
		return instance;
	
}

public Object get(String x) {
	return map.get(x);
}
	
	
}

