package view;

import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import entities.Person;

import java.io.File;

public class Language implements ILanguage 
{
	Map<String,String> translations = new HashMap<String,String>();
	
	public Language(String filelang) throws FileNotFoundException
	{

		Scanner terms = new Scanner(new File(filelang));
		while(terms.hasNextLine())
		{
			String term = terms.nextLine();
			translations.put(term.split(":")[0], term.split(":")[1]);
		}
		terms.close();
	
	}
	
	@Override
	public String translate(String code)
	{
		return 	translations.containsKey(code) 	?
				translations.get(code)			:
				code							;
	}

	@Override
	public String render(Person p) {
		// TODO Auto-generated method stub

	String myClassName  = p.getClass().getSimpleName().toUpperCase();

	String oldField   = translations.get(myClassName);
	
	
	Map<String,String> newMap = p.toMap();
	String newField="";
	
	
	for (String key :  p.toMap().keySet()) 
	{
		
		newField = 
				oldField
				.replace
				(
					"["+key+"]", 
					newMap.get(key)
				);
	}
	return newField;
	
	}
	
	
	
	
	
	
	
}
