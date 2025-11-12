package entities;

public class Nte extends Employee
{
	protected String activity;

	public String getActivity() {
		return activity;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public String errors()
	{
		return super.errors() +
				(activity == null || activity.equals("") ? "MISSING ACTIVITY\n" : "");
	}
	
	@Override
	public String toString() {
		 	return "ID : "+this.id+
				"NAME ="+this.name+
				"SURNAME="+this.surname+
				"SALARY"+this.salary+
			   "EXPERIENCE"+this.experience+
				"Activity: " + activity;
	}
	
}
