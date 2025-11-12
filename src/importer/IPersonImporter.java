
package importer;
	import java.util.List;
	import entities.*;

	/**
	 * Definisce il contratto che i ProductImporter REALI
	 * DOVRANNO implementare. Fa da loro tipo formale.
	 * @author Ferdinando
	 *
	 */
	public interface IPersonImporter 
	{
		/**
		 * restituisce una lista di Product, letti da una sorgente qualunque
		 * @return
		 */
		
		/**
		 * Restituisce i soli prodotti validi
		 * @return
		 */
		List<Person> valid();
		
		/**
		 * restituisce i soli prodotti NON validi
		 * @return
		 */
		List<Person> invalid();
		
		/**
		 * Avrò una lista di errori
		 * @return
		 */
		List<String> errors();
		
		default List<Person> all()
		{
			List<Person> res = valid();
			res.addAll(invalid());
			return res;
		}
		
	
		
		
		default String debug()
		{
			String res = "INVALID\n";
			for(Person p:   invalid())
				res+=p.debug()+"\n";
			res+="CONVERSION ERRORS\n";
			for(String error:errors())
				res+=error+"\n";
			return res;
		}
		
	
		
		
		
		default boolean hasErrors()
	
		{
			return invalid().size()>0 || errors().size()>0;
		}
		


	}
	
	
	
	
	

