package ASSIGNMENT2;

import ASSIGNMENT2.Employee4;
import ASSIGNMENT2.FullTimeEmp;
import ASSIGNMENT2.PartTimeEmp;

class FullTimeEmp extends Employee4{
	
	void salary()
	{
		System.out.println("The salary of full time employee is:50000" );
	}
}
class PartTimeEmp extends Employee4{
	
	void salary() {
		System.out.println("The salary of part time employee is:10000");
	}


}

public class Employee4{
	void salary()
	{
	System.out.println("The id of employee is:101");
	System.out.println("The name of employee is:Lala Prasad");
}
	public static void main(String[] args) {
	String emp_id="101";
	String emp_name="Lala Prasad";
	
	
	System.out.println("The id of employee is:"+emp_id);
	System.out.println("The name of employee is:"+emp_name);
	Employee4 e;
	e=new PartTimeEmp();
	e.salary();
	e=new FullTimeEmp();
	e.salary();
	
	
		
	

	}

}

