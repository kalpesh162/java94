/*
Replace Vowels with Vowel Count

Problem: Replace vowels with the order they appear.

Input: International

Output: 1nt2rn3t45n6l
*/
public class Example02  {
/*
public String replaceVowelWithConstant(String input){


	return ;
}

*/
	public static void main(String[] args) {		
						String input="International";
            int cnt=1;
            StringBuilder sb=new StringBuilder();   // Output
            String sequnce="aeiouAEIOU";

            for(int i=0;i<input.length();i++){
            	char letter=input.charAt(i);  
            	String vowelCheck=String.valueOf(letter);
            	 if(sequnce.contains(vowelCheck)){
            	 		sb.append(cnt); cnt++;
            	 }	
            	 else{
            	 	   sb.append(input.charAt(i));
            	 }

            }
            // arr --> String new String(arr)  String.valueOf()
              System.out.println(String.valueOf(input));
              System.out.println(sb);      
	}
}