class Student{
	 private int id;
	 private String name;
	 private final int[] marks;
	  public static final String subjects[]=new String[5];
	 //public static final String subjects[]={"PHY","CHEM","MATH","BIO","ENG"};

	 static {
	 	//subjects={"PHY","CHEM","MATH","BIO","ENG"}; // wont work 	
	 	 subjects[0]="PHY";
	 	 subjects[1]="CHE";
	 	 subjects[2]="BIO";
	 	 subjects[3]="MATH";
	 	 subjects[4]="ENG";
	 	 
	 }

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
	 	   System.out.println("marks  "+marks); [I@db53421]
	 }
	 */
	  void displayStudent(){
	 	   System.out.println("ID  "+id);
	 	   System.out.println("Name  "+name);
	 	   System.out.println("marks  ");
	 	 for(int i=0;i<marks.length;i++){
	 	 	 System.out.println(subjects[i] + "  "+ marks[i]);
	 	 }
	 }
	 

}

public class Example03  {
	public static void main(String[] args) {
         int marks[]={55,66,77,88,99};  // ref type
		Student student=new Student(5,"Raveena",marks);
		student.displayStudent();
		int arr[]={44,55,66,77,88};
		//student.marks=arr;
		//student.setMarks(arr); even this cant we do if we have setter for marks
		
	}
	
}