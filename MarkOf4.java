import java.util.Scanner;


public class MarkOf4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
		
		double total, avg;
		
		System.out.print("Enter first marks: ");
        double mark1 = sc.nextDouble();
		
		System.out.print("Enter Second Marks: ");
        double mark2 = sc.nextDouble();
		
		System.out.print("Enter Third Marks: ");
        double mark3 = sc.nextDouble();
		
		System.out.print("Enter Fourth Marks: ");
        double mark4 = sc.nextDouble();
		
		total=mark1+mark2+mark3+mark4;
		avg=total/4;
		System.out.print("Total marks are: " + total);
		System.out.print("Average of 4 marks is: " + avg);
		if (avg>=80){
			System.out.print("Grade is A");
		}
		else if(avg>=65){
			System.out.print("Grade is B");
		}
		else if (avg>=50){
			System.out.print("Grade is C");
		}
		else{
			System.out.print("Grade is F");
		}
		sc.close();
	}
}
			
		
		
		
		