/*
✅ Q7. Move Vowels to End (Sorted), Keep Consonants First

Problem: Separate consonants and vowels. Keep consonants in order and append sorted vowels.

Input: International

Output: ntrntnlAaeio
*/
import java.util.Arrays;
class Example02 {

	public static void main(String[] args) {
		
		String input="International";
		String onlyvowels="aeiouAEIOU";
		StringBuilder vowels=new StringBuilder();
		StringBuilder consonant=new StringBuilder();
		// visit one by one charcter
		for(int i=0;i<input.length();i++){
			char letter=input.charAt(i);
			 if(onlyvowels.contains(String.valueOf(letter))){
			 		vowels.append(letter);
			 }else{
			 	 consonant.append(letter);
			 }
		}

     // vowels  --> Sort  ==> char[]  --> Arrays.sort() --> char[] --> String
     // char arr1[]=vowels.toCharArray();  Arrays.sort(arr1);  String.valueOf(arr1)	

	char arr1[]=vowels.toString().toCharArray();
	Arrays.sort(arr1);
	char arr2[]=consonant.toString().toCharArray();
	Arrays.sort(arr2);


	  String res=String.valueOf(arr1).concat( String.valueOf(arr2));	
    
     System.out.println(res);
     //res.append(vowels).append(consonant).toString();
		// one charcter will check isVowel or not
		// if vowel --> add Vowel Container
		// else consonants Container
		// vowels+consonants
	}
	
}

//Arrays.sort(char [])