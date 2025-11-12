package entities;

public abstract class Employee extends Person
{
	protected double salary;
	protected int experience;
	
	
	
	
	public String errors()
	{
		return super.errors() +
			   (salary < 0 || experience <0 ? "SALARY OR EXPERIENCE ERROR \n" : "");
			   
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
		
	}
		
	
	
	
}
