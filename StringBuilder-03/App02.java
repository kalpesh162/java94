class Instrument{
	 void play(){
	 	System.out.print("....");
	 }
}

class Guitar extends Instrument {
	void play(){
	 	System.out.print("....");
	 }
}

class Violin extends Instrument {
	void play(){
	 	System.out.print("....");
	 }
}

class Flute extends Instrument {
	void play(){
	 	System.out.print("....");
	 }
}

class Point{

}

public class App02 {

	static void orchestra(Instrument []arr){
         for(Instrument i1 :arr)
			tune(i1);
	}

	static void tune(Instrument i){

	}


	public static void main(String[] args) {
		
		Instrument arr[]={new Instrument(),new Violin(),new Flute(),new Guitar()};

		orchestra(arr);

		Guitar g1=new Guitar();

		if(g1 instanceof Instrument){
			System.out.println("Guitar");
		}

		Point p1=new Point();

		/*
		if(p1 instanceof Instrument){
			System.out.println("------");
		}
		else{
			System.out.println("NOT ");
		}
		*/

	}
		 

	
}