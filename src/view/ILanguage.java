package view;
import entities.*;
import java.util.*;
public interface ILanguage 
{

	String translate(String code);

	
	
	String render(Person p);
	
	
	
	
	default String renderAll(List<Person> x) {
		
		String s ="";
		
		for (Person p : x) {
			s+= render(p) +"\n";
		}
		
		return s;
		
	}
	 
	
	
}
	
	
