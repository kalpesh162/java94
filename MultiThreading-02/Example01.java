class Harry extends Thread {
	@Override
	public void run(){
			for(int i=1;i<=10;i++){
				System.out.println(Thread.currentThread().getName()+"  --> "+5*i);
			}
	}
}

public  class Example01  {
	public static void main(String[] args) {
		  // main thread
		Harry h1=new Harry();
		h1.setName("Harry");
		h1.start();
		for(int i=1;i<=10;i++){
				System.out.println(Thread.currentThread().getName()+"  --> "+11*i);
			}

			System.out.println(Thread.currentThread().activeCount());
	}
	
}