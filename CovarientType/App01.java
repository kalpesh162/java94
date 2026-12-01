class Grain{
	// This example gives idean about Covarient return type
    Grain process(){
		 System.out.println("Processing Grain");
		 return new Grain();
	}

}

class WheatMill extends Grain{
	@Override
	WheatMill process(){
		 System.out.println("Wheat Processing Grain");
		 return new WheatMill();
	}

}

class BajarMill extends Grain{
	@Override
	BajarMill process(){
		 System.out.println("Bajara Processing Grain");
		 return new BajarMill();
	}

}

class RiceMill extends Grain{
	@Override
	RiceMill process(){
		 System.out.println("Rice Processing Grain");
		 return new RiceMill();
	}

}



public class App01{
	public static void main(String[] args) {
		
	}
}