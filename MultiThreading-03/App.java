class Harry extends Thread{
	 @Override
	 public  void run(){
	 	  for(int i=1;i<=5;i++){
	 	  	System.out.println(Thread.currentThread().getName()+""+(5*i));
	 	  }
	 }
}
class Potter extends Thread{
	 @Override
	 public  void run(){
	 	  for(int i=1;i<=5;i++){
	 	  	System.out.println(Thread.currentThread().getName()+""+(11*i));
	 	  }
	 }
}
class Emma extends Thread{
	 @Override
	 public  void run(){
	 	  for(int i=1;i<=5;i++){
	 	  	System.out.println(Thread.currentThread().getName()+""+(13*i));
	 	  }
	 }
}

class App {

	public static void main(String[] args) {
			Harry h1=new Harry();
			h1.setName("Harry");
			Potter p1=new Potter();
			p1.setName("Potter");
			Emma e1=new Emma();
			e1.setName("Emma");

			h1.start();
			
			p1.start();
			e1.start();
			


				  for(int i=1;i<=5;i++){
	 	  	System.out.println(Thread.currentThread().getName()+""+(17*i));
	 	      }

	}
	
}