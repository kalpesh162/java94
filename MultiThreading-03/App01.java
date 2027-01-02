class Table{  // Resource 

  		synchronized void printTable(int n){
			 for(int i=1;i<=5;i++){
		 	  	System.out.println(Thread.currentThread().getName()+""+(5*i));
		 	  	try{Thread.sleep(1000);}catch(InterruptedException e){}
		 	  }
  		}

}

class Harry extends Thread{
	Table table;

	Harry(Table table){ this.table=table;}

	 @Override
	 public  void run(){
	 	  table.printTable(5);
	 }
}
class Potter extends Thread{
	Table table;
	Potter(Table table){ this.table=table;}

	 @Override
	 public  void run(){
	 	  table.printTable(11);
	 }
}
class Emma extends Thread{
	 Table table;
	Emma(Table table){ this.table=table;}

	 @Override
	 public  void run(){
	 	 table.printTable(13);
	 }
}


public class App01  {

	public static void main(String[] args) {

		Table table=new Table();  // Resource

		Harry h1=new Harry(table);
		Potter p1=new Potter(table);
		Emma e1=new Emma(table);
		h1.setName("H");
		p1.setName("P");
		e1.setName("E");

		h1.start();
		p1.start();
		e1.start();
		
	}
	
}