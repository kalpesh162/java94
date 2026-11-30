class Student{
	 private int id;
	 private String name;
	 private final int[] marks;

	 Student(int id,String name,int marks[]){
	 	this.marks=new int[5];
	 	this.id=id;
	 	this.name=name;
	 	//this.marks=marks;
	 	for(int i=0;i<this.marks.length;i++)
	 		 this.marks[i]=marks[i];
	 }

	 /*
	 void displayStudent(){
	 	   System.out.println("ID  "+id);
	 	   System.out.println("Name  "+name);
	 	   System.out.println("marks  "+marks);
	 }
	 */
	  void displayStudent(){
	 	   System.out.println("ID  "+id);
	 	   System.out.println("Name  "+name);
	 	   System.out.println("marks  ");
	 	   for(int m:marks)
	 	   	System.out.println(m);
	 }

}

public class Example02  {
	public static void main(String[] args) {
         int marks[]={55,66,77,88,99};  // ref type
		Student student=new Student(5,"Raveena",marks);
		student.displayStudent();
		int arr[]={44,55,66,77,88};
		//student.marks=arr;
		
	}
	
}