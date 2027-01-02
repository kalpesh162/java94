/*
✅ Q14. Append Word Position to Each Word

Problem: Append word number (starting from 1) to each word.

Input: hello i am java developer

Output: hello1 i2 am3 java4 developer5
*/
public class AppendWord {
	public static String appendWord(String input){
			// split the String
		     String words[]=input.split(" ");
		     int cnt=1;
		   // take cnt
		   // iterate Array
		     // store res after appending
		     String res="";
		     for(String s : words){	   		 
		     	res=res+s+cnt+" ";
		     	cnt++;
		     }
		     return res.trim();
	}
	public static String appendWord2(String input){
			// split the String
		     String words[]=input.split(" ");
		     int cnt=1;
		    // take cnt
		   // iterate Array
		   // store res after appending
		     StringBuilder res=new StringBuilder(input.length());
		     for(String s : words){
		   		res.append(s).append(cnt).append(" ");
		   		cnt++;
		     }
		     res.deleteCharAt(res.length()-1);	
		     return res.toString();

	}

	public static void main(String[] args) {

			String input="hello i am java developer";

			String res=appendWord(input);
			System.out.println(res);
	}

}