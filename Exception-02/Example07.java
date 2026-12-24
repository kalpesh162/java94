import java.io.File;
import java.io.IOException;
public class Example07  {
	static  void f1()   {  // throws ArithmeticException()
		 f2();
	}
	static void f2()    {    // throws ArithmeticException()
			System.out.println(11/0);   // ArithmeticException();
	}

	public static void main(String[] args)   {  // throws ArithmeticException()
		
		   f1();
	}
	
}

// UnChecked Exception need not to be propagate
// They automaticalluy

