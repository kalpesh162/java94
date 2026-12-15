public class Example05  {

	public static void main(String[] args) {
			
			String s1=new String("Hello");
			String s3=s1.concat("Bye");
			String s2=new String("HelloBye");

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