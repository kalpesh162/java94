class A{
	// When method implementation is logically complete in that case you marks as method as final
	final void f1(){
		System.out.println("A:: f1() ");
	}
}

class B extends A{
/*   we can not override final method
	@Override
	 void f1(){
	
	}
*/

}

class Example04{
	public static void main(String[] args) {
			B b1=new B();
			b1.f1();
	}	
}

