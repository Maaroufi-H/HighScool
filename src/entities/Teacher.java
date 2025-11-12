package entities;

public class Teacher extends Employee
{
	protected String subject;

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}
	
	public String errors()
	{
		return super.errors() +
			   (subject.equals("") || subject == null ? "MISSING SUBJECT\n" : "");
			   
	}
	
	@Override
	public String toString() {
		 	    return "ID : "+this.id+
				"NAME ="+this.name+
				"SURNAME="+this.surname + 
				"SALARY"+this.salary+
				"EXPERIENCE"+this.experience+
			    "Subject: " +	subject;
	}
	
	
}
