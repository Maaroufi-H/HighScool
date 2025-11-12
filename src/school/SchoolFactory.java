package school;

import java.sql.SQLException;

public abstract class SchoolFactory {

	
	public static ISchool make(String dbmsName) throws ClassNotFoundException, SQLException {
		return new School1(dbmsName);
		
	}
	
	
}
