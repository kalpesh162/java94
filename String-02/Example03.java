public class Example03{
	public static void main(String[] args) {
		
		String str1="Apple";
		String str2="Apple";
		String str3="Grapes";

		// int compareTo(String)   return 0  EQUAL

		// Comparable    --> int compareTo(String )

		// class String implements Comparable

		System.out.println(str1.compareTo(str2));
		System.out.println(str1.compareTo(str3));  // 65  -  71 = -6
		System.out.println(str3.compareTo(str1));  // 75  -  65 =  6


	}
}