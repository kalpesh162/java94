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
				try{
					Thread.sleep(100);
				}catch (InterruptedException e) {
						System.out.println("---> "+e);
				}
			}
	}
	
	
}
class Babli implements Runnable{
	@Override
	public void run(){
			for(int i=1;i<=10;i++){
				System.out.println(Thread.currentThread().getName()+"  --> "+11*i);
				try{
					Thread.sleep(100);
				}catch (InterruptedException e) {
						System.out.println("---> "+e);
				}
			}
			
	}

}



public class Example03  {

	public static void main(String[] args) {

		Banti b1=new Banti("AA");
		Babli b2=new Babli();  // Work
		
		Thread t1=new Thread(b2,"BB");

		b1.start();
		try{
		b1.join();	  // join after my execution
	}catch (Exception e) {
			System.out.println("Join "+e);
	}

		t1.start();
		try{
		t1.join();
	}catch (InterruptedException e) {
			System.out.println("---> "+e);
	}

	// main
		for(int i=1;i<=10;i++){
				System.out.println(Thread.currentThread().getName()+"  --> "+23*i);
		}

		
	}
	
}