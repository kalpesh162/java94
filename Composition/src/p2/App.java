package p2;
import p1.Employee;
import p1.Address;

public class App {

	public static void main(String[] args) {
			
		Employee emp1=new Employee(11,"Kareena",56565);
			
		Address add1=new Address("Juhu Beach","Mumbai",421124);

		emp1.setAddress(add1);

		emp1.showEmployee();

		Address add2=emp1.getAddress();
		System.out.println(add2);


		System.out.println("++++++++++++++++++++++++");
		System.out.println(emp1);
		
		Address add3=new Address("FC ROAD","PUNE",100010);
		Employee emp2=new Employee(12,"RRR",45454,add3);


	}
	
}