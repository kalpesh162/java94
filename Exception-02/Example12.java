import java.io.FileReader;
import java.util.Scanner;
import java.io.IOException;
public class Example12  {

	static  void f1(String fileName)  throws IOException  {
			FileReader fr=new FileReader(fileName);	
            
            int op=fr.read();
            while(op!=-1){
            	System.out.print((char)op);
            	op=fr.read();
            }

	}

	public static void main(String[] args)   {
		String nameOfFile;
			Scanner scanner=new Scanner(System.in);
			System.out.println("Enter File With Location");
			nameOfFile=scanner.nextLine();
		try{
		   f1(nameOfFile);
		}catch(IOException e){
			System.out.println(e);
		}

		System.out.println("END****");
	}
	
}
