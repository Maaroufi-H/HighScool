package driver;
import entities.*;
import importer.*;
import school.ISchool;
import view.*;

import java.io.FileNotFoundException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.swing.*;

import config.Config;

public class MainNuovo {

    
    
    public static void main(String[] args) 
    {
		// TODO Auto-generated method stub

    	Config config  = Config.getConfig();
         ILanguage eng  = (ILanguage)config.get("lang");
        ISchool  firstschool  =(ISchool)config.get("school");
        IPersonImporter mapfile = (IPersonImporter) config.get("importer");
    	

		List<Person> validlist = mapfile.valid();
		System.out.print(validlist);
		Scanner in = new Scanner(System.in);
		
		System.out.println(" SELECT YOUR CHOICE  \n");
		System.out.println(" 1-list  \n");
		System.out.println(" 2-import from map file to mySQL \n");

String x = in.nextLine();

switch (x) {

case "list":
	System.out.println(eng.renderAll(validlist));
    break;
case "sql" :
	try {
		firstschool.importPersons(validlist);
	System.out.println("success");
	} catch (SQLException e) {
		// TODO Auto-generated catch block
System.out.println("problem at copying on sql");
break;
	}
 


}


		
	}

}
