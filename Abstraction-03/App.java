interface BlackAndWhite{
	 void blackAndWhiteScreen();
}
interface Color {
		void colorScreen();
}
interface ThreeD{
	void threeDScreen();
}
interface fourD{
	void fourDScreen();
}
class Screen implements BlackAndWhite,Color,ThreeD,fourD{
	public void blackAndWhiteScreen(){ }
	public  colorScreen(){}
	public threeDScreen(){}
	public fourDScreen(){}
}
class App  {
	static void m1(BlackAndWhite bw){
		bw.blackAndWhiteScreen();
	}


	public static void main(String[] args) {
		
		Screen screen=new Screen();
		m1(screen);
	}
	
}