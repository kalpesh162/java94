// resource
class Table{
	    void printTable(int n){
	  	//...
	    synchronized (this){
	  	 for(int i=1;i<=10;i++){
	  	 	System.out.println(Thread.currentThread().getName()+ "  "+(n*i));
	  	 	try{Thread.sleep(1000);}catch(InterruptedException e){ }
	  	 }
	  }
	 //....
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

public class App1  {

	public static void main(String[] args) {
		Table table=new Table();  // resource
		
		Tom t1=new Tom(table);
		t1.setName("Tom");
		Jerry j1=new Jerry(table);
		j1.setName("jerry");

		t1.start();
		j1.start();
	}
	
}