public class Example07  {
	public static void main(String[] args) {
		// char[]  --> String     String (char arr[])
		String s1="Hello";
		// Convert String --> char Array
		char arr[]=s1.toCharArray();

		for(char letter:arr)
		System.out.println(letter);

		String setence="Hello I Love India";
		
		String words[]=setence.split(" ");

		for(int i=0;i<words.length;i++)
			System.out.println(words[i]);

		for(String s:words)
			System.out.println(s);

		System.out.println("----------------------------");

		String web="www.google.com";

		String tokens[]=web.split("\\.");  

		for(String s:tokens)
			System.out.println(s);





	}
	
}