public class Example04 {
	public static void main(String[] args) {	
		//StringBuilder	insert(int offset, boolean b)  overloaded 
		StringBuilder sb=new StringBuilder("ABDEF");
		sb.insert(2,'C');

		System.out.println(sb);

		//StringBuilder	replace(int start, int end, String str)
		// ABCDEF
		sb.replace(2,2,String.valueOf('G'));
		System.out.println(sb);

		//ABGCDEF

		//void	setCharAt(int index, char ch)
		sb.setCharAt(2,' ');

		System.out.println(sb);

		StringBuilder sb2=new StringBuilder("Hello I Love STORIES");
		sb2.replace(8,12,"HATE");
		System.out.println(sb2);

		//String	substring(int start)	
        //String	substring(int start, int end)
		//StringBuilder reverse();


	}
	
}