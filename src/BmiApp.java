
public class BmiApp {
	
	public static void main(String[] args) {
		
		HumanData human = new HumanData();
		human.height = 1.82;
		human.weight = 70.0;
		
		BmiCalc calc = new BmiCalc();
		double bmiData = calc.bmi(1.82,70);
		
		calc.judgeBmi(bmiData);
	}

}
