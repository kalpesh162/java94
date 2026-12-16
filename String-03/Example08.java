public class Example08  {

	public static void main(String[] args) {
			
			String s1="Hello";
			String s3="Hello"+"Bye";
			String s2="HelloBye";

			// String constant computation happens at compile time
			// s1+"Bye"  --> (s1 ref(varaible))+bye  new OBject  (HelloBye) heap Area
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