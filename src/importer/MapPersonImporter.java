package importer;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import entities.HatemException;
import entities.Person;
import entities.PersonFactory;

public class MapPersonImporter  implements IPersonImporter{

	
	
	
	
	
String nameFile ;
	
	
	List<Person> valid = new ArrayList<Person>();
	List<Person> invalid = new ArrayList<Person>();
	List<String> errors = new ArrayList<String>();

	
	
	public MapPersonImporter(String x) {
		nameFile =x;
		try {
			_read();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}

	
	
	private void _read() throws FileNotFoundException {
	
	
	Person p ;

	
	try
	{
		Scanner s = new Scanner(new File(nameFile));
		while(s.hasNextLine())
		{
	
			String parts[] = s.nextLine().split(",");
			
			
			Map<String,String> map = new HashMap<String,String>();
			
			for(String part:parts)
				map.put(part.split(":")[0], part.split(":")[1]);

 
		
			p = PersonFactory.make(map);
		
	   		if (p.isValid())
					valid.add(p);
	   		else
	   			invalid.add(p);

		}
		}
		catch(HatemException e) {
			errors.add(e.getMessage());
		}
	
	}				




   public List<Person> valid() {
		// TODO Auto-generated method stub
		return valid;
	}



	public List<Person> invalid() {
		// TODO Auto-generated method stub
		return invalid;
	}



	public List<String> errors() {
		// TODO Auto-generated method stub
		return errors;
	}




}
