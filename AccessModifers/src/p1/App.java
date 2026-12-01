package p1;
public class App  {

	public static void main(String[] args) {
		
		A a1=new A();
		//System.out.println(a1.x);   // x is private
		System.out.println(a1.y);
		System.out.println(a1.z);
		System.out.println(a1.w);

		//a1.f1();   // private 
		a1.f2();
		a1.f3();
		a1.f4();

		System.out.println("---------------------");
		B b1=new B();
		System.out.println(b1.y);
		System.out.println(b1.z);
		System.out.println(b1.w);
		b1.f2();
		b1.f3();
		b1.f4();

	}
	
}