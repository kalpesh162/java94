public class Example03  {

	public static void main(String[] args) {
			
			String s1="Hello";
			String s2=new String("Hello");

			if(s1.equals(s2)){
			System.out.println("Equal");
			}
			else{
				System.out.println("NOT Equal");
			}

			// ==
			if(s1==s2){
				System.out.println("Equal");
			}
			else{
				System.out.println("NOT Equal");
			}


	}
	
}