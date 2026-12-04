interface CanFly{
	void fly();
}
interface CanFight{
	 void fight();
}
interface CanSwim{
	 void swim();
}

class ActionCharcter{
	 public void fight(){
	 	  System.out.println("fight ....");
	 }
}

 class Hero extends ActionCharcter implements CanFly,CanSwim,CanFight{
 	 @Override
 	 public void swim(){
 	 	 System.out.println("swim ....");
 	 }
 	 @Override
 	 public void fly(){
 	 	 System.out.println("flying ....");
 	 }
 }




public class Action{

    
    static void one(CanFly f){
    		f.fly();
    }
    static void two(CanSwim s){
    		s.swim();
    }
    static void three(CanFight f){
    	f.fight();
    }




	public static void main(String[] args) {

		Hero akshay=new Hero();

		one(akshay);
		two(akshay);
		three(akshay);
		
	}
}