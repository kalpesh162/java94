public class Example04  {

	public static void main(String[] args) {
		
			//System.out.println(11/0); // throw ArithmeticException()
			throw new ArithmeticException("/ by zero");

			System.out.println("Hi");  // unreachable statement
	}
	
}

/*
java:8: error: unreachable statement
                        System.out.println("Hi");
*/