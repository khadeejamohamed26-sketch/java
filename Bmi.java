import java.util.Scanner;

public class Bmi{
	
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your BMI: ");
		Double BMI=sc.nextDouble();
		
		if (BMI<18.5) {
			System.out.println("BMI of " + BMI+" is Underweight");
		}
		else if(BMI>=18.5 && BMI<=24.9) {
			System.out.println("BMI of " + BMI+" is Normal");
		}
		else if(BMI>=25 && BMI<=29.9) {
			System.out.println("BMI of " + BMI+" is Overweight");
		}
		else{
			System.out.println("BMI of " + BMI+" is Obese");
		}
		sc.close();
	}
}