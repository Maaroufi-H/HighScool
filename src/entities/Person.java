package entities;

public abstract class Person extends Entity {

	String name;
	String surname;

	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSurname() {
		return surname;
	}
	public void setSurname(String surname) {
		this.surname = surname;
	}
	
	
	public String errors() {
	String s="";
	if (this.id <= 0 )
	
		s+= "ID INFERIOR OR IS  ZERO";
		
	   if (this.name.equals("") || this.name==null)
		   s+=  "NAME NOT VALID";
	   
	   if (this.surname.equals("") || this.surname ==null)
		   s+=  "SURNAME NOT VALID";
	  
	   return s;
					
		
		
		
	}
	
	
	
	
	
}
