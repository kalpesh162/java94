class Engine{
	 void on(){
	 	System.out.println("Engine On");
	 }
	 void oFF(){
	 	System.out.println("Engine OFF");
	 }
}

class Window{
	 void rollUp(){
			System.out.println("rollUp Window");
	 }
	 void rollDown(){
	 	System.out.println("rollDown Window");
	 }
}

class Door{
	void openDoor(){
			System.out.println("openDoor ");
	}
	void closeDoor(){
		System.out.println("closeDoor ");
	}
}

class Wheel{
	  void inflate(){
	  	 	System.out.println("inflate Wheel");
	  }
}


public class Car{
	Engine engine=new Engine();
	Window window=new Window();
	Door leftDoor=new Door();
	Door rightDoor=new Door();
	Wheel wheels[]=new Wheel[4];

	Car(){
		for(int i=0;i<4;i++){
			 wheels[i]=new Wheel();
		}
	}

	public static void main(String[] args) {
			Car car=new Car();
			car.leftDoor.openDoor();

			car.wheels[2].inflate();
	}
}