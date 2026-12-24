public class App01  {

	public static void main(String[] args) {
		
		int arr[]={11,22,33,44,55};

		String s=null;
		try{
		System.out.println(arr[7]);
		System.out.println(s.length());
	}
	catch(ArrayIndexOutOfBoundsException | NullPointerException e){
		System.out.println(e);  //java.lang.ArrayIndexOutOfBoundsException: 7
		e.printStackTrace();
	}

  // if we are using multiple catch its good idea to use | for specifying Exception

	}
	
}