public class Example05  {
	String s;
	public static void main(String[] args) {
		String str="";
		//String s;  // inside methos local variable must be intialized
		System.out.println(str.isEmpty());
		//System.out.println(s);
		//String	replace(char oldChar, char newChar)
		String movie="Hum Apke Hai Kaun";

		String res=movie.replace('H','T');
		System.out.println(movie);
		System.out.println(res);

		//String	replace(CharSequence target, CharSequence replacement)
		String film="Hum Dil De Chuke Sanam Hum Dil De Chuke Sanam";
		String res1=film.replace("Hum","Tum");
		System.out.println(film);
		System.out.println(res1);

		//String	replaceFirst(String regex, String replacement)
		String res2=film.replaceFirst("Hum","Tum");
		System.out.println(res2);

		if('A'<'B')
			System.out.println("AA");
	}
	
}