package p1;
public class Employee  {
	private int id;
	private String name;
	private double salary;
	//has-a
	private Address address;
	public Employee(){ }
	public Employee(int id,String name,double salary){
		this.id=id; this.name=name; this.salary=salary;
	 }

	public Employee(int id,String name,double salary,Address address){
		this.id=id; this.name=name; this.salary=salary; this.address=address;
	 }

	 public void setId(int id) { this.id=id;}
	 public void setName(String name) { this.name=name;}
	 public void setSalary(double salary) { this.salary=salary;}

	 public int getId(){ return id;}
	 public String getName() { return name;}
	 public double getSalary() { return salary;}

	 @Override
	 public String toString(){
		return "Employee:  "+id+"="+name+"="+salary + address;
	}

	public void setAddress(Address address){
		 this.address=address;
	}

	public Address getAddress(){
		return address;
	}

	public void showEmployee(){
		System.out.println("--------------------");
		System.out.println(this.id);
		System.out.println(this.name);
		System.out.println(this.salary);
		System.out.println(this.address.getLandMark());
		System.out.println(this.address.getCity());
		System.out.println(this.address.getPincode());
	}
}