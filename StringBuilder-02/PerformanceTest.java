public class PerformanceTest  {

	public static void main(String[] args) {
		StringBuffer sb1=new StringBuffer("Kareena");
		StringBuilder sb2=new StringBuilder("Raveena");

		long start1=System.currentTimeMillis();
		for(int i=1;i<=1000000000;i++){
			 sb1.append("Kapoor");
		}
		long end1=System.currentTimeMillis();

		long start2=System.currentTimeMillis();
		for(int i=1;i<=1000000000;i++){
			 sb2.append("Tandon");
		}
		long end2=System.currentTimeMillis();

		System.out.println("StringBuffer  :  "+(end1-start1) + " ms");
		System.out.println("StringBuilder :  "+(end2-start2) + " ms");

	}
	
}