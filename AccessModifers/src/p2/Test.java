package p2;
import p1.A;

// import static p1.A.f5

public class Test  {

	public static void main(String[] args) {
		A a1=new A();
		//System.out.println(a1.x);   // x is private
		//System.out.println(a1.y);
		//System.out.println(a1.z);
		System.out.println(a1.w);

		//a1.f1();   // private 
		//a1.f2();
		//a1.f3();
		a1.f4();

		System.out.println("---------------");

		D d1=new D();
		// x y not here  f1()  f2()
		/*
		 System.out.println(d1.z);
		System.out.println(d1.w);  --> Work
		d1.f3();
		d1.f4();  --> Works
		*/

		d1.methodD();

	}
	
}