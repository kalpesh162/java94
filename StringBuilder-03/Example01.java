public class Example01  {

	public static void main(String[] args) {

		StringBuilder sb1=new StringBuilder("Kareena");
		StringBuilder sb2=new StringBuilder("Kareena");

		if(sb1==sb2){
			System.out.println("Equal");
		}
		else{
			System.out.println("NOT Equal");
		}
         // equals()  hascode()  not overriden in StringBuilder
		if(sb1.equals(sb2)){
			System.out.println("Equal");
		}
		else{
			System.out.println("NOT Equal");
		}


		
	}
	
}