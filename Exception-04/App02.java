
// In JAVA 7 intoduced this  |    // Error Code 
public class App02  {

	public static void main(String[] args) {
		
		int arr[]={11,22,33,44,55};

		String s=null;
		try{
		System.out.println(11/0);
		System.out.println(s.length());
	}
	catch(ArithmeticException | Exception e){
		System.out.println(e);  //java.lang.ArrayIndexOutOfBoundsException: 7
		e.printStackTrace();
	}

    // if we are using | for specifying Exception
	// make not not mention Parent Child Exception Type

	}
	
}