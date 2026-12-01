package p1;

public class A{
	private int x=11;
	int y=22;
	protected int z=33;
	public  int w=44;

	private void f1(){
		System.out.println("f1() private");
	}
	 void f2(){
		System.out.println("f2() default");
	}
	protected void f3(){
		System.out.println("f3() protected");
	}
	 public void f4(){
		System.out.println("f4() public ");
	}
}