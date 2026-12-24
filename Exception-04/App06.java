public class App06{
	public static int test() {
	    try {
	        return 10;
	    } finally {
	        System.out.println("Finally runs");
	    }
	}
	public static void main(String[] args) {
			
			 System.out.println("--->  "+test());		
	}


}
