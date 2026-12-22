public class Example02  {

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
		}catch(Exception e){  // Generic Catch Block
			System.out.println(e);
		}

		System.out.println("END");
	}
	
}

// try with multicatch