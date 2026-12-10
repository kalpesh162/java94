public class Example02{
	public static void main(String[] args) {
		
		String str="Hello";
		// public int length()
		System.out.println(str.length());

		// public char charAt(int index)
		for(int i=0;i<str.length();i++){
			System.out.println(str.charAt(i));
		}

		// public int codePointAt(int index)
		//ASCII CODE   UNICODE
		System.out.println(str.codePointAt(0));

		// public int indexOf(char )
		System.out.println(str.indexOf('l'));

		// public int lastIndexOf(char )
		System.out.println(str.lastIndexOf('l'));

	}
}