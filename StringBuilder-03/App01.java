/*
java.lang.Object{
	 public String toString(){
	 	return getClass()+"@"+hascode();
	 }

	 public int hascode(){

	 }

	 public boolean equals(Object o){
	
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
	
	 @Override
	 public boolean equals(Object obj){
		Point p2=(Point)obj;
		if(this.x==p2.x && this.y==p2.y) return true;

		return false;
	 }


}


class App01  {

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
	}
	
}