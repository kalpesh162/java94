interface Instrument{   // Instrument is a Type
	   int x=11;  // public static final int x=11;
	  void play();  // public abstract void play();
}

/*
abstract class Guitar implements Instrument{

}
*/

class Guitar implements Instrument{
		@Override
		public void play(){
			System.out.println("Guitar :: play");
		}
}
class Violin implements Instrument{
		@Override
		public void play(){
			System.out.println("Violin :: play");
		}
}
class Flute implements Instrument{
		@Override
		public void play(){
			System.out.println("Flute :: play");
		}
}

public class App{
    
	 static void tune(Instrument i){
	 	  i.play();
	 }

     static void orchestra(Instrument arr[]){
     		for(Instrument i:arr)
     			  tune(i);
     }


	public static void main(String[] args) {
        // Instrument i1=new Instrument();  // can not be creates
        // not able to create interface object

		Instrument arr[]={new Violin(),new Guitar(),new Flute()};

		orchestra(arr);

		System.out.println(Instrument.x);
	}
}