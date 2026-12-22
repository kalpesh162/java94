/*
Replace Vowels with Vowel Count

Problem: Replace vowels with the order they appear.

Input: International

Output: 1nt2rn3t45n6l
*/
public class Example01  {

	public static void main(String[] args) {
			
			String input="International";

			char arr[]=input.toCharArray();
            int cnt=1;

            for(int i=0;i<arr.length;i++){

            		if(arr[i]=='a'||arr[i]=='e' || arr[i]=='i' || arr[i]=='o'|| arr[i]=='u'){
            			arr[i]=(char)(48+cnt);
            			cnt++;

            		}else if(arr[i]=='A'||arr[i]=='E' || arr[i]=='I' || arr[i]=='O'|| arr[i]=='U'){
            			arr[i]=(char)(48+cnt);
            			cnt++;
            		}
            }

            // arr --> String new String(arr)  String.valueOf()
              System.out.println(String.valueOf(input));
            System.out.println(String.valueOf(arr));


	}
	
}