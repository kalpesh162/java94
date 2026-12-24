public class App08{
	public static int test() {
	    try {
	    	  int x=11/0;
	        return 10;
	    }
	    catch(ArithmeticException e){
	    	System.out.println(e);
	    	return 22;
	    } 
	    finally {
	        System.out.println("Finally runs");
	      //  return 11;
	    }
	}
	public static void main(String[] args) {
			
			 System.out.println("--->  "+test());	

			 System.out.println("END");	
	}


}
