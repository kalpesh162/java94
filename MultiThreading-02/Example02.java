//Thread(Runnable target, String name)	
//Thread(String name)
class Banti extends Thread{

	Banti(String name){
		super(name);
	}

	@Override
	public void run(){
			for(int i=1;i<=10;i++){
				System.out.println(Thread.currentThread().getName()+"  --> "+5*i);
			}
	}
	
}
class Babli implements Runnable{
	@Override
	public void run(){
			for(int i=1;i<=10;i++){
				System.out.println(Thread.currentThread().getName()+"  --> "+11*i);
			}
	}

}



public class Example02  {

	public static void main(String[] args) {

		Banti b1=new Banti("AA");
		Babli b2=new Babli();  // Work
		
		Thread t1=new Thread(b2,"BB");

		b1.start();

		t1.start();
		try{
		Thread.sleep(1000);
	}catch (InterruptedException e) {
			System.out.println("---> "+e);
	}
		for(int i=1;i<=10;i++){
				System.out.println(Thread.currentThread().getName()+"  --> "+23*i);
		}

		
	}
	
}