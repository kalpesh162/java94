public class Example02  {

	public static void main(String[] args) {
		StringBuilder sb1=new StringBuilder("Kareena");
		String sb2=new String("Kareena");

		/*
		if(sb1==sb2){
			System.out.println("Equal");
		}
		else{
			System.out.println("NOT Equal");
		}
		*/
         // equals()  hascode()  not overriden in StringBuilder
		if(sb1.equals(sb2)){
			System.out.println("Equal");
		}
		else{
			System.out.println("NOT Equal");
		}

		System.out.println("+++++++++++++++++++++++++");
		if(sb2.equals(sb1)){
			System.out.println("Equal");
		}
		else{
			System.out.println("NOT Equal");
		}


		
	}
	
}