/*
java.lang.Object{
	 public String toString(){
	 	return getClass()+"@"+hascode();
	 }
	 public int hascode(){
			return Objects.hash();
	 }
	 public boolean equals(Object obj){
	 	  if(this==obj) return true;  
	     return false;
	 }
}
*/
class Point{
	int x; int y;
	Point(int x,int y){ this.x=x; this.y=y;}
	// setter
	//getter
	void displayPoint(){
		 System.out.println(x+"  "+y);
	}
	@Override
	public String toString(){
	 	return "x : "+x+"  Y: "+y;
	 }
}

// What happen if we dont override Equals ?
// Why we need to Override equals method
// Why i write this example?  This exmaple demostarte two Object Equality
class App  {
	public static void main(String[] args) {
		
		Point p1=new Point(11,22);
		System.out.println(p1);
		Point p2=new Point(11,22);
		System.out.println(p2);
		// p1 is ref  --> Object  [p1 is different Object]
		// p2 is ref  --> Object  [p2 is different Object]

		if(p1.equals(p2)){
			System.out.println("Equal");
		}
		else{
			System.out.println("NOT Equal");
		}
		System.out.println("------------------------");
		if(p1.equals(p1)){
			System.out.println("Equal");
		}
		else{
			System.out.println("NOT Equal");
		}
	}
	
}