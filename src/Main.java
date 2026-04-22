
public class Main {

	public static void main(String[] args) {
		
		DogData pochi = new DogData();
		
		pochi.name = "ポチ";
		pochi.age = 3;
		
		DogDataPrinter printer = new DogDataPrinter();
		
		printer.printDogData(pochi);
		
		

	}

}
