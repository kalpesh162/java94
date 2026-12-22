import java.io.File;
import java.io.IOException;
public class Example10  {
	static  void f1() throws Exception{
		 f2();
	}
	static void f2() throws Exception {
			File file=new File("hello.txt");
			file.createNewFile();	

			Thread.sleep(1000);
	}

	public static void main(String[] args) throws Exception{
		   f1();
	}
	
}

// throws keyword only used with methods
// By using throws keyword we redirecting an exception to the caller methods
// we can throws multiple exception at a time