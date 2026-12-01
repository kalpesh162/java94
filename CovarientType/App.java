class Grain{
    Grain process(){
		 System.out.println("Processing Grain");
		 return new Grain();
	}

}

class WheatMill extends Grain{
	@Override
	Grain process(){
		 System.out.println("Wheat Processing Grain");
		 return new WheatMill();
	}

}

class BajarMill extends Grain{
	@Override
	Grain process(){
		 System.out.println("Bajara Processing Grain");
		 return new BajarMill();
	}

}

class RiceMill extends Grain{
	@Override
	Grain process(){
		 System.out.println("Rice Processing Grain");
		 return new RiceMill();
	}

}



public class App{
	public static void main(String[] args) {
		
	}
}