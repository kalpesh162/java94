/*
boolean	contains(CharSequence s)	
boolean	contentEquals(CharSequence cs)	
boolean	contentEquals(StringBuffer sb)	
*/
public class Example01{
	public static void main(String[] args) {
			String str1="India";
			String	str2="India";
			System.out.println(str1.contains(str2));
			String s1="Hello India";
			System.out.println(s1.contains(str2));

			System.out.println("------------------");

			String sent="Hello I love India";

			System.out.println(sent.contains("love"));
			System.out.println(sent.contains("llo"));

			System.out.println("----------------------------------");
			System.out.println(sent.contentEquals("love"));
			System.out.println(sent.contentEquals("llo"));

			System.out.println(str1.contentEquals(str2));

	}
}