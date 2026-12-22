public class App02 {
	static void f1(){
       System.out.println("In f1 ");
       f2();
        System.out.println("In f1 END ");
	}
	static void f2(){
		 System.out.println("In f2 ");
       	f3();
        System.out.println("In f2 END ");
		
	}
	static void f3(){
		 System.out.println("In f3 ");
      	  int x=11; int y=1;  
      	try{
      	  System.out.println(x/y);    // ArithmeticException

      	  // ...  
      	}catch(ArithmeticException e){
      		System.out.println("Exception Handled");
      	}

       
        System.out.println("In f3 END ");
	}
	public static void main(String[] args) {
		  System.out.println("In Main Method");
		  f1();
		  System.out.println("In Main END ");
	}
	
}