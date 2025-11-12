package entities;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public abstract class Entity {

	protected int id;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	
public abstract String errors();

public boolean isValid() {
	if (errors().equals(""))
		return true;
	else 
		return false;
}



	
	
public String debug() {
return 
"PROBLEM WITH CLASS \n"+
this.getClass().getSimpleName()+
"ERRORS = \n"+
this.errors()+
"CURRENT STATE IN MAO \n"+
this.toMap();
}


public Map<String,String> toMap(){

	Map<String ,String> res  = new HashMap<String,String>();

//this  : io stesso ,un oggetto di tipo entity
//this.getClass() : la mia classe CONCRETA
// this.getclass().getMethodds vettore di metodi dela classe
// m è una variabile locale al for;
for (Method m : this.getClass().getMethods()) {
	
	if (m.getName().startsWith("get")) {
	//equivale a this.m().toString()
		try {
			res.put(m.getName().replace("get", "").toLowerCase(),m.invoke(this).toString());
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
		res.put(m.getName().replace("get", ""), "forbidden");
		} catch (IllegalArgumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			// TODO Auto-generated catch block
			res.put(m.getName().replace("get", ""), "forbidden");
		}
		catch (NullPointerException e) {
			// TODO Auto-generated catch block
			res.put(m.getName().replace("get", ""), "");
		}
		}
	}


return res;
}
/*
 * restituisce stato corrente dell oggetto
 * sotto forma di mappa string string
 * i numero vengono trasformati in stringhe
 *
 */
public void fromMap(Map<String,String> data) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
//RICOSTRUISCE LO STATO DELL OGGETTO A PARTIRE DI UNA MAPPA 
	for (Method m : this.getClass().getMethods() ) {
		
		if (m.getName().startsWith("set")) 
		{
			String fieldName = m.getName().replace("set", "").toLowerCase();
		//se la mappa non contiene fielname,
			if (!data.containsKey(fieldName)) continue ;
	
	String typeName = m.getParameters()[0].getType().getName();
	switch (typeName) {
	case "java.lang.String" : 
	m.invoke(this, data.get(fieldName));
		break;
	case "int" :
		m.invoke(this, Integer.parseInt(data.get(fieldName)));
		break;
	
	case"double":
		m.invoke(this, Double.parseDouble(data.get(fieldName)));
break;
default:
			
			
		/*	System.out.println(m.getName());
		System.out.println(m.getParameters()[0].getName());
		System.out.println(m.getParameters()[0].getType().toString());*/

		}
		
	}
	
}
}
	
	
}
