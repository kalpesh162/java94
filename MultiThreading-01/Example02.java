
// public static Thread currentThread()
// ref --> toString

class MyThread extends Thread{
	@Override
	public void run(){
		// task
		for(int i=1;i<=10;i++){
			System.out.println(5*i);
		}
		System.out.println("In Run Method  "+Thread.currentThread());
	}
}
public class Example02  {
	public static void main(String[] args) {
		System.out.println("In Main Method "+Thread.currentThread());
		MyThread t1=new MyThread();
		t1.start();
		for(int i=1;i<=10;i++){
			System.out.println(10*i);
		}
	}
	
}