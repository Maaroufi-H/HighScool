package entities;

public class Student extends Person {

	double average;
	int year;
	
	
	public double getAverage() {
		return average;
	}
	public void setAverage(double average) {
		this.average = average;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	
	
	public String errors () {
		String s  =super.errors();
		String s1="";
	    String s3=s+s1;
	   if (this.average < 0 || this.average >10)
	    s1 +=  "INVALID AVERAGE";
	  
	   if (this.year< 0 || this.year>5) 
		s1 +=   "INVALID YEAR";
	 
	  return s3;
	 
	
}

	public String toString() {
		return  "\nID : "+this.id+
				"\nNAME ="+this.name+
				"\nSURNAME="+this.surname+
				"\nAVERAGE="+this.average+
				"\nYEAR ="+this.year;
	}
	
	
}