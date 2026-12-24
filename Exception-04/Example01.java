/*
Q10. Find the Longest Word

Problem: Print the longest word in a sentence.

Input: welcome to international airport

Output: international

*/
public class Example01{

	public static String longestWord(String input){

		String words[]=input.split(" ");
		int len=0;
		String longest="";
		for(String word:words){
			if(word.length()>len){
				len=word.length();
				longest=word;
			}
		}
		
		return longest;

	}

	public static void main(String[] args) {
			String res=longestWord("welcome to international airport");
			System.out.println(res);

	}
}