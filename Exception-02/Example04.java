import java.util.Scanner;
public class Example04 {
	public static void main(String[] args) {
	   	int index;
	   	Scanner scanner=new Scanner(System.in);
       int arr[]={11,22,0,66};
       index=scanner.nextInt();
    	try{
       			System.out.println(arr[index]);
       			   System.out.println("Enter");
       				try{
       					int n=scanner.nextInt();
       				  	System.out.println(arr[index]/arr[n]);
       				  }catch(ArithmeticException e){
       				  	  System.out.println(e);
       				  }
       			 System.out.println("(((()))))");
   		
   		}catch(ArrayIndexOutOfBoundsException e){
   			System.out.println("In ArrayIndexOutOfBoundsException");
   			System.out.println(e);
   			
   		}
   		System.out.println("END");
	}
	
}