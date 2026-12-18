public class Example03  {

	public static void main(String[] args) {
		
		StringBuilder sb=new StringBuilder("Hello");

		//char charAt(int index)
		//public int indexOf(String str)  

		System.out.println(sb.indexOf("l"));

		// char --> String   String.valueOf(letter)
		System.out.println(sb.lastIndexOf("l"));
		//StringBuilder	delete(int start, int end)	
		//StringBuilder	deleteCharAt(int index)

		StringBuilder sb1=new StringBuilder("Hello I Love India");

		System.out.println("After DELEET  "+sb1.delete(0,6));
		System.out.println(sb1);

		System.out.println(sb1.deleteCharAt(0));

	}

	
}