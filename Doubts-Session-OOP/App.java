class Cycle{
	 void ride(){
	 	System.out.println("Riding Bike");
	 }
}

class UniCycle extends Cycle{
	@Override
	void ride(){
	 	System.out.println("UniCycle Bike");
	 }
}
class BiCycle extends Cycle{
	@Override
	void ride(){
	 	System.out.println("BiCycle Bike");
	 }
}
class TriCycle extends Cycle{
	@Override
	void ride(){
	 	System.out.println("TriCycle Bike");
	 }
}


class App{
	public static void main(String[] args) {

		Cycle c1=new BiCycle();
		
	}
}