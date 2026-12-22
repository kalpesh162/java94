import java.io.FileReader;
import java.util.Scanner;
import java.io.IOException;
public class Example11  {

	static  void f1(String fileName)  throws IOException  {
			FileReader fr=new FileReader(fileName);	
            
            int op=fr.read();
            while(op!=-1){
            	System.out.print((char)op);
            	op=fr.read();
            }

	}

	public static void main(String[] args) throws IOException   {
		String nameOfFile;
			Scanner scanner=new Scanner(System.in);
			System.out.println("Enter File With Location");
			nameOfFile=scanner.nextLine();
		   f1(nameOfFile);
	}
	
}