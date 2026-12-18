public class Example02  {

	public static void main(String[] args) {
		
		StringBuilder sb=new StringBuilder();  // capacity

		System.out.println(sb.length());
		System.out.println(sb.capacity());  // Default Capacity 16

		sb.append("1234567890123456");
		System.out.println(sb.capacity());  // Default Capacity 16
		sb.append("A");
		System.out.println(sb.capacity()); 

		// NEW Capacity = CC * 2+2

		StringBuilder sb1=new StringBuilder(100);

		





	}
	
}