public class Example09  {

	public static void main(String[] args) {
			
			String s1="Hello";
			String s3="Hello".concat("Bye");
			String s2="HelloBye";

			if(s3.equals(s2)){
			System.out.println("Equal");
			}
			else{
				System.out.println("NOT Equal");
			}

			// ==
			if(s3==s2){
				System.out.println("Equal");
			}
			else{
				System.out.println("NOT Equal");
			}


	}
	
}