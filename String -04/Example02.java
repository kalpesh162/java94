import java.util.Arrays;
public class Example02 {
    // convert char[]  to  String
	public static void main(String[] args) {
		//static String	copyValueOf(char[] data)

		char arr[]={'A','B','C'};

		String s1=new String(arr);
		System.out.println(s1);

		String str=String.copyValueOf(arr);
		System.out.println(str);

		// static String valueOf(char arr[])
		String res=String.valueOf(arr);
		System.out.println(res);

		String op=Arrays.toString(arr);
		System.out.println(op);	
	
		}
	
}