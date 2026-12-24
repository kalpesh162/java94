public class App07{
	public static int test() {
	    try {
	    	  int x=11/0;
	        return 10;
	    } finally {
	        System.out.println("Finally runs");
	    }
	}
	public static void main(String[] args) {
			
			 System.out.println("--->  "+test());	

			 System.out.println("END");	
	}


}
