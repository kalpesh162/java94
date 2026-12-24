
import java.util.Scanner;
public class Example08{

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
			
			try{
				 System.exit(1);
				 System.out.println(11/0);
				 System.out.println("Hi");
			}catch(Exception e){
				System.out.println("catch Block");
			}
			finally{
				 System.out.println("finally Block");
				 scanner.close();
			}


	}
	
}