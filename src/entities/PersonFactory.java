package entities;

import java.util.HashMap;
import java.util.Map;

import javax.print.attribute.HashAttributeSet;

public class PersonFactory {

	
	
	
	public static Person make(Map<String,String> mymap) throws HatemException {
	
		
	String type = mymap.get("type");
	if (!mymap.containsKey("type"))
		throw new HatemException("type ixistent !");
	
	
	
	
	
	
	Person p=null;
		switch(type) {
		
		case "student":
			p = new Student();
			break;
		
		case "teacher":
			p=new Student();
			break;
			
		case "nte" :
			p= new Nte();
			break;
			default:
		}	
			try{
				p.fromMap(mymap);
			}catch (Exception e) {
				e.printStackTrace();
			}
		
		
		
			
	
	return p;
	}
		
	//----------------------------------------------------------------------------------------
	public static Map<String ,String> _CsvToMap(String x) throws HatemException{
		
		String values[] = x.split(",");
		
		String type= values[0];
	
		Map<String, String > map = new HashMap<String, String>();
		
		map.put("student","type,id,name,surname,average,year");
		map.put("teacher","type,id,name,surname,salary,experience,subject");
		map.put("nte","type,id,name,surname,salary,experience,activity");
if (!map.containsKey(type))
	throw new HatemException("attention,verify your class name in your csv file ");
		
		
	String mapValori = map.get(type);
	String mapV[] = mapValori.split(",");
    if (mapV.length!=values.length)
	throw new HatemException("Arrays are not equal,verify your parameteres numbers ");
	for (int i=0 ;i<mapV.length ; i++)
	map.put(mapV[i], values[i]);
		
		
		return map;
		}
	//----------------------------------------------------------------------------------------	
	public static Person make(String x) throws HatemException {
		
		return make(_CsvToMap(x));
		
	}
		
		
		
		
	}
	
	
	
	
	
	

