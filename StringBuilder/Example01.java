public class Example01 {

	public static void main(String[] args) {
		
		String s1="Kareena";
		s1.concat("Kapoor");
		System.out.println(s1);

		// Mutability
		StringBuilder sb=new StringBuilder("Kareena");
		sb.append("Kapoor");
		System.out.println(sb);



	}
	
}