package com.kodewala.sb.query;

public class QueryGenerator {
	public StringBuilder generateQuery(int salary, String empID) 
	{
		StringBuilder query = new StringBuilder("Select *  from empolyee"); //created sb object 
		
		if (salary > 0)
		{
			query.append("Where salary = " + salary);// modifying the existing object
			
		}
		else if(empID != null)
		{
			query.append("Where empID = "+ empID); // modifying the existing object
		}
		else
		{
			query.append(";"); // modifying the existing object
		}
		return query;
	}
}
