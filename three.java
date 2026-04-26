import java.util.Scanner;

public class three{
	
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number: ");
		int num=sc.nextInt();
		
		if (num%3==0 && num%5==0) {
			System.out.println("Divisible by both 3 and 5");
		}
		// || means OR so its comparing.
		else if (num%3==0 || num%5==0) {
			System.out.println("Divisble by either 3 or 5");
		}
		else{
			System.out.println("Divisble by neither 3 or 5");
		}
		sc.close();
	}
}