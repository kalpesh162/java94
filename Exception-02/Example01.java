public class Example01  {

	public static void main(String[] args) {
		
		int arr[]={11,22,0,55};
		String str=null;
		String num="1234A";
		try{
		 int n=Integer.parseInt(num);
		 System.out.println(str.length());
		 System.out.println(arr[3]);		
		 System.out.println(arr[1]/arr[2]);
		 //...
		}catch(ArithmeticException e){
			System.out.println(e);
		}catch(ArrayIndexOutOfBoundsException e){
			System.out.println(e);
		}catch(NullPointerException e){
			System.out.println(e);
		}catch(Exception e){  // Exception e=new NumberFormatException();
			System.out.println(e);
		}

		System.out.println("END");
	}
	
}

// try with multicatch
/*
try{

}catch(Type t1){

}catch(Type t2){
	
}catch(Type t3){
	
}
*/
// Note  : While writing multi catch Exception Hierachy should be Child to Parent Type

// other wise you get compile time error