// If class has abstract method then logically class in incomplete
// so compulsary we have to make class as Abstract
// If we write class as Abstarct but we dont add method any abstract then will not
// get Compile Time Error
// Not necessary if class is abstract then inside method should be abstract
abstract class Instrument{
	// abstract method doesnt have body
	// When method is logically incomplete
	 abstract void play();  

}
  class Guitar extends Instrument{
  	@Override
  	void play(){
  		System.out.println("Guitar::play");
  	}
}
 class Violin extends Instrument{
  	@Override
  	void play(){
  		System.out.println("Violin::play");
  	}
}
 class Flute extends Instrument{
  	@Override
  	void play(){
  		System.out.println("Flute::play");
  	}
}

class App  {
	static void orchestra(Instrument arr[]){
		for(Instrument i:arr)
			i.play();
	}
	public static void main(String[] args) {
		//Instrument is abstract; cannot be instantiated
		//Instrument i1=new Instrument();
		//i1.play();
		// Can we create an Object of abstract class ?
		Guitar g1=new Guitar();
		g1.play();

		Instrument i1=new Guitar();
		i1.play();

		Instrument arr[]={new Guitar(),new Violin(),new Flute()};

		orchestra(arr);

	}
	
}