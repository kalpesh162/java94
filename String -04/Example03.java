public class Example03 {
	public static void main(String[] args) {
		String str="Hello I Love India";
		// public boolean starstWith(String)
		// public boolean endsWith(String)
		System.out.println(str.startsWith("Hello"));

		System.out.println(str.endsWith("Hello"));
		System.out.println(str.endsWith("India"));		

		//static String	format(String format, Object... args)
		int age=23;  String name="Kalpesh" ;  double marks=44.44;

		System.out.printf("%-5d %-20s %-4.2f \n",age,name,marks);

		String res=String.format("%-5d %-20s %-4.2f ",age,name,marks);
		System.out.println(res);

		//byte[]	getBytes()

		String s1="ABCD";
		byte arr[]=s1.getBytes();
		for(byte val:arr)
			System.out.println(val);

	}
	
}
/*
public String toString(){
	 return String.format("%-5d %-20s %-4.2f ",age,name,marks);
}
*/