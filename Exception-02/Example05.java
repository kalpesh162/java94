import java.io.File;
import java.io.IOException;
public class Example05 {

	public static void main(String[] args) {
		System.out.println("START");
		File file=new File("movies.txt");
		try{
		file.createNewFile();
	}catch(IOException e){
		System.out.println(e);
	}

	System.out.println("END");

	}
	
}

/*
	try{
		file.createNewFile();
	}catch(Exception e){
		System.out.println(e);
	}

*/