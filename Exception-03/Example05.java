class Point{
    int x; int y;
    Point(int x,int y){ this.x=x; this.y=y;}

}

public class Example05 {

	public static void main(String[] args) {
			
			Point p1=new Point(11,22);

			Point p2=new Point(33,66);

			p1=p2;
				


	}	
}