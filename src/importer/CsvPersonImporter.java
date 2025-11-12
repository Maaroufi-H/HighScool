package importer;
import entities.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CsvPersonImporter implements IPersonImporter   {

// list.csv
	String nameFile ;
	
	
	List<Person> valid = new ArrayList<Person>();
	List<Person> invalid = new ArrayList<Person>();
	List<String> errors = new ArrayList<String>();

	
	
	public CsvPersonImporter(String x) {
		nameFile =x;
		_read();
		
	}
	
	
	private void _read(){
	
	try {
		Scanner file = new Scanner(new File (nameFile));
		while (file.hasNext()) {
		Person p = PersonFactory.make(file.nextLine());

	    if (p.isValid())  valid.add(p);
			   
		else  invalid.add(p);
			    
		}
	
	    }catch (HatemException e) {
		System.out.println("problem at product creation ");	
		}catch(FileNotFoundException e) {
			e.printStackTrace();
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