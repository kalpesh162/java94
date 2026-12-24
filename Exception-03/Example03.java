
//RuntimeException(String){}
class InvalidAgeException extends RuntimeException{
	// data
	public InvalidAgeException(){}
	public InvalidAgeException(String desc){
		super(desc);
	}
	// methods
}
public  class Example03  {
	static boolean isValidAge(int age){
			if(age>18){
				 System.out.println("Valid For To Vote");
			}
			else{
				throw new InvalidAgeException("Not A Valid Age "+age);
			}
			return true;
	}

	public static void main(String[] args) {
			int age=16;
			try{
			 isValidAge(age);
			}catch(InvalidAgeException e){
				System.out.println(e);
			}

			 System.out.println("END");

			 String num="123A";
			 int value=Integer.parseInt(num);

				
	}
	
}