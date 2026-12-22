import java.io.File;
import java.io.IOException;
public class Example08  {
	static  void f1() {
		 f2();
	}
	static void f2() {
			File file=new File("hello.txt");
			try{
			file.createNewFile();
			}catch(IOException e){

			}	
	}

	public static void main(String[] args){
		
		   f1();
	}
	
}

// 