
class MyRunnable implements Runnable{
	@Override
	public void run(){
		for(int i=1;i<=10;i++){
			System.out.println(5*i);
		}
		System.out.println("In Run Method  "+Thread.currentThread());
	}
}


// Thread(Runnable)
public class Example03{
	public static void main(String[] args) {
		
		MyRunnable run=new MyRunnable();
		Thread t1=new Thread(run);

		//t1.run();  no new thread creates here main still works this run method
		t1.start();
		t1.start();
		// internally start method will create new Thread it give memory 
		// it give separate stack to execute instructions
		System.out.println("In main Method  "+Thread.currentThread());

	}
}