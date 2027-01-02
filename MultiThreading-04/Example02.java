class Counter{
	 int cnt=0;

	 public  void increment(){
	 	 cnt++;
	 }
}

class Tom extends Thread{
	Counter counter;
	 
	 Tom(Counter counter){ this.counter=counter;}
	 @Override
	 public void run(){
	 	 for(int i=1;i<=10000;i++)
	 	counter.increment();
	 }
}

class Jerry extends Thread{
	 Counter counter;
	 
	 Jerry(Counter counter){ this.counter=counter;}
	 @Override
	 public void run(){
		for(int i=1;i<=10000;i++)
	 	counter.increment();
	 }
}

public class Example02  {

	public static void main(String[] args) {
		Counter counter=new Counter();
		Tom t1=new Tom(counter);
		t1.setName("Tom");
		Jerry j1=new Jerry(counter);
		j1.setName("jerry");

		t1.start();

		j1.start();

		System.out.println("Show Me Count  "+counter.cnt);

		try{Thread.sleep(10000);}catch(InterruptedException e){}
		
		System.out.println("Show Me Count  "+counter.cnt);

		
	}
	
}