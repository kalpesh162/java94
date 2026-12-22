
public class Example03  {

	public static void main(String[] args) {
		
		int arr[]={11,22,0,55};
		String str=null;
		String num="1234A";
		try{
		 int n=Integer.parseInt(num);
		 System.out.println(str.length());
		 System.out.println(arr[3]);		
		 System.out.println(arr[1]/arr[2]);
		 //...
		}
		catch(Exception e){  // Exception e=new NumberFormatException();
			System.out.println(e);
		}catch(ArrayIndexOutOfBoundsException e){
			System.out.println(e);
		}catch(NullPointerException e){
			System.out.println(e);
		}
		catch(ArithmeticException e){
			System.out.println(e);
		}

		System.out.println("END");
	}
	
}

/*
Example03.java:18: error: exception ArrayIndexOutOfBoundsException has already been caught
                }catch(ArrayIndexOutOfBoundsException e){
                 ^
Example03.java:20: error: exception NullPointerException has already been caught
                }catch(NullPointerException e){
                 ^
Example03.java:23: error: exception ArithmeticException has already been caught
                catch(ArithmeticException e){
                ^
                */