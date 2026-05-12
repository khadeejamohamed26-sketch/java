import java.util.Scanner;

public class MultipleOf5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number");
		int num=sc.nextInt();
		
		if(num%5==0){
			System.out.print(num + " Is a multiple of 5");
		}
		else{
			System.out.print(num + " is not a multiple of 5");
		}
		sc.close();
	}
	
}