package school;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entities.*;
public interface ISchool {

	List <Person> persons() throws SQLException, HatemException;
	List <Person> persons(String key) throws SQLException, HatemException;
	List <Person> importPersons(List <Person> importable) throws SQLException;
	
	/**
	 * Business Intelligence
	 * @return
	 * @throws HatemException 
	 * @throws SQLException 
	 */
	default List<String> productTypes() throws SQLException, HatemException
	{
		List<String> res = new ArrayList<String>();
		for(Person product:persons())
		{
			String newtype = product.getClass().getSimpleName();
			boolean found = false;
			//Algoritmo di RICERCA sequenziale
			for(String previous:res)
				if(previous.contentEquals(newtype))
				{
					found = true;
					break;
				}
			if(!found)
				res.add(newtype);
		}
		return res;
		
	}
	
}
