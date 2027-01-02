// resource
class Table{
	    void printTable(int n){
	  	 for(int i=1;i<=10;i++){
	  	 	System.out.print(Thread.currentThread().getName()+ "  "+(n*i));
	  	 	System.out.println("   "+Thread.currentThread().getPriority());
	  	 	try{Thread.sleep(1000);}catch(InterruptedException e){ }
	  	 }
	  }
}

class Tom extends Thread{
	Table table;
	 
	 Tom(Table table){ this.table=table;}
	 @Override
	 public void run(){
	 	table.printTable(5);
	 }
}

class Jerry extends Thread{
	 Table table;
	 
	 Jerry(Table table){ this.table=table;}
	 @Override
	 public void run(){
		table.printTable(11);
	 }
}

public class App2  {

	public static void main(String[] args) {
		Table table=new Table();  // resource
		
		Tom t1=new Tom(table);
		t1.setName("Tom");
		Jerry j1=new Jerry(table);
		j1.setName("jerry");
		j1.setPriority(15);  // java.lang.IllegalArgumentException
		t1.setPriority(1);  // We can not rely on Priority
		t1.start();
		j1.start();


		System.out.println("MIN_PRIORITY-->  "+Thread.MIN_PRIORITY);
		System.out.println("MAX_PRIORITY-->  "+Thread.MAX_PRIORITY);
		System.out.println("NORM_PRIORITY-->  "+Thread.NORM_PRIORITY);
	}
	
	// This depends on OS
}

/*
Don't rely on thread priorities when designing your multithreaded application.
Because thread-scheduling priority behavior is not guaranteed, use thread
priorities as a way to improve the effi ciency of your program, but just be sure
your program doesn't depend on that behavior for correctness.
*/