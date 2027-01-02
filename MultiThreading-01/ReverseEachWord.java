/*
✅ Q13. Reverse Each Word in Sentence

Problem: Reverse each individual word in the sentence.

Input: hello i am java developer

Output: olleh i ma avaj repoleved

*/
//olleh i ma avaj repoleved 
public class ReverseEachWord{
		public static String reverseEachWord(String input){
				String words[]=input.split(" ");
				String res="";
				for(int i=0;i<words.length;i++){
					   //words[i]
					   //StringBuilder(String).reverse()
					   //StringBuilder(String).reverse().toString()
					   res=res+new StringBuilder(words[i]).reverse().toString()+" ";
				}
				return res.trim();
		}

		public static void main(String[] args) {
				
				String input="hello i am java developer";

				String output=reverseEachWord(input);
			
				System.out.println(output);
			}	
}
