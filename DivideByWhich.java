import java.util.Scanner;

public class DivideByWhich {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number: ");
        int num = sc.nextInt();
		
		if (num%2==0 && num%7==0){
			System.out.print(num + " is divisible by both 2 and 7");
		}
		else if(num%2==0 || num%7==0){
			System.out.print(num + " is divisble by either 2 or 7");
		}
		else{
			System.out.print(num + " is divisble by neither 2 or 7");
		}
		sc.close();
	}
}
  