package view;

import java.io.FileNotFoundException;

public abstract class ILanguageFactory 
{
	private final static String _LANGPATH="lang\\";
	private final static String _EXT=".lang";
	
	public static ILanguage make(String lang)
	{
		ILanguage res = null;
		
		try 
		{
			res = new Language(_LANGPATH+lang+_EXT);
		} 
		catch (FileNotFoundException e) 
		{
			res = new DummyLanguage();
		}
		return res;		
	}
}
