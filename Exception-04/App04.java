import java.io.FileReader;
import java.io.IOException;
public class App04 {
	public static void main(String[] args) {
			FileReader fr=null;
			try{
			fr=new FileReader("D:/C-Demos/basic_01.c");

			int val=fr.read();

			while(val!=-1){
				System.out.print((char)val);
				val=fr.read();
			}	
		}
		catch(IOException e){
			System.out.print(e);
		}
		finally{
		   if(fr!=null){
		   	 try{
		   	  fr.close();
		   	 }catch(IOException e){
		   	 	
		   	 }
		   }
		   	System.exit(0);
		}
	}
	
}