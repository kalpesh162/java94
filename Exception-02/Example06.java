import java.io.File;
import java.io.IOException;
public class Example06  {
	static  void f1() throws IOException{
		 f2();
	}
	static void f2() throws IOException {
			File file=new File("hello.txt");
			file.createNewFile();	
	}

	public static void main(String[] args) throws IOException{
		
		   f1();
	}
	
}

// throws keyword only used with methods
// By using throws keyword we redirecting an exception to the caller methods
// we can throws multiple exception at a time