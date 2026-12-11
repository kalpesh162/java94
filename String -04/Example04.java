public class Example04  {
	// public int indexOf(int ch)
	// public int indexOf(String s)
	public static void main(String[] args) {
		
		String str="lets try to learn java programming to";
		//int	indexOf(int ch, int fromIndex)
		System.out.println(str.indexOf('a'));
		System.out.println(str.indexOf('a',15));
		//int	lastIndexOf(int ch, int fromIndex)

		System.out.println(str.indexOf("to"));
		System.out.println(str.lastIndexOf("to"));

	}
	
}