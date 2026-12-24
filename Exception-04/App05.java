import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
public class App05 {
	public static void main(String[] args) {
			try(FileReader fr=new FileReader("D:/C-Demos/basic_01.c"); 
				Scanner scanner=new Scanner(System.in)){

				    int val=fr.read();

					while(val!=-1){
						System.out.print((char)val);
						val=fr.read();
					}	

			}catch(IOException e){
					System.out.println("..."+e);
			}
	}
	
}