public class Example06{
	public static void main(String[] args) {
		String film="Hum Dil De Chuke Sanam";
		// public String substring(int start)  start>=

		String res1=film.substring(4);
		// public String substring(int start,int end)  start>=
		
		String res2=film.substring(4,10);  //start>=  end<	
		System.out.println(res1);
		System.out.println(res2);
		int num=12;

		String number=String.valueOf(num);
		System.out.println(number);
		// What is boxing ?
		// Conversion of primitive into ref type called as Boxing
		Integer i1=new Integer(number);
		Integer i2=Integer.valueOf(num);

		System.out.println(Integer.toBinaryString(num));

		System.out.println("---------------------------");
		// What is UnBoxing?
		// Conversion of ref type into primitive type
		String digit="1234";
		int res=Integer.parseInt(digit);
		System.out.println(res);
	}
}

/*
static String	valueOf(boolean b)	
static String	valueOf(char c)	
static String	valueOf(char[] data)	
static String	valueOf(char[] data, int offset, int count)	
static String	valueOf(double d)	
static String	valueOf(float f)	
static String	valueOf(int i)	
static String	valueOf(long l)	
static String	valueOf(Object obj)
*/