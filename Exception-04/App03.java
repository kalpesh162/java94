import java.io.FileReader;
import java.io.IOException;
public class App03 {
	public static void main(String[] args) {
			try{
			FileReader fr=new FileReader("D:/C-Demos/basic_01.c");

			int val=fr.read();

			while(val!=-1){
				System.out.print((char)val);
				val=fr.read();
			}

			fr.close();
		}
		catch(IOException e){
			System.out.print(e);
		}
	}
	
}