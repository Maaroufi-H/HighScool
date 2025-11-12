package school;
import importer.*;
import entities.*;
import view.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class School1  implements ISchool{

	Connection cnx ; 
	String databaseName;
	Statement state;
    ResultSet resultset;
	public School1(String dbms) throws ClassNotFoundException, SQLException {
   
		Class.forName("com.mysql.jdbc.Driver");
	 cnx  = DriverManager.getConnection("jdbc:mysql://localhost:3306/"+dbms, "root", "root");
	 databaseName = dbms;
	 
	 }
	
	
	
	//---------------------------------------------------------------------------------------------------------

	
	
	public List<Person> persons() throws SQLException, HatemException {
		// TODO Auto-generated method stub
		return persons("");
	}

//---------------------------------------------------------------------------------------------------------
	private Map<String,String> _resultSetToMap(ResultSet res) throws SQLException{
	Map<String,String> map  = new HashMap<>();
		for (int i=0 ; i<res.getMetaData().getColumnCount() ;i++)
			map.put(res.getMetaData().getColumnLabel(i), res.getString(i));
	
		
	
	
	return map;
	}
	
	//---------------------------------------------------------------------------------------------------------

	public List<Person> persons(String key) throws SQLException,HatemException
	{
	
		List<Person> list  = new ArrayList<Person>();
		String query  ="select * from persons where name =% key %";
	
		if  (  (key==null) || (key.equals("")) )
				query  = "select * from persons";
		        
		state  = cnx.createStatement();
		resultset  = state.executeQuery(query);
	
		while (resultset.next())
		list.add(PersonFactory.make(_resultSetToMap(resultset)));
		
		return list;
		
		
	}
	


	
	//---------------------------------------------------------------------------------------------------------

	
	
	
	
	
	
	public List<Person> importPersons(List<Person> importable) throws SQLException {
		// TODO Auto-generated method stub
List<Person> persons  = new ArrayList<Person>();
Map<String,String> insertions  = new HashMap<String, String>();
String modifiedq="";
insertions.put("studente", "insert into persons(id,name,surname,average,year) values ('[id]', '[name]', '[surname]','[average]','[year]' ");
insertions.put("teacher", "insert into persons(id,name,surname,salary,experience,subject) values ('[id]', '[name]', '[surname]','[salary]','[experience]','[subject]'");
insertions.put("nte", "insert into persons(id,name,surname,salary,experience,activity) values ('[id]', '[name]', '[surname]','[salary]','[experience]','[activity]'");
String getquery="";
for (Person p : importable) {
	for (String x : insertions.keySet()) {
	if (p.getClass().getSimpleName().toLowerCase().equals(x) )
		getquery = insertions.get(x).toLowerCase();

Map<String,String> tampon = p.toMap();
for (String s : tampon.keySet())
	modifiedq = getquery.replace("["+s+"]", tampon.get(s));
    persons.add(p);

	}
}

state = cnx.createStatement();
state.executeQuery(modifiedq);
System.out.println("ADDED SUCCEFFULLY");
return persons;
}


	}


