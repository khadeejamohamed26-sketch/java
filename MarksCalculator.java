import java.util.Scanner;

public class MarksCalculator{
	
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        // Input marks
        System.out.print("Enter marks for Subject 1: ");
        double sub1 = sc.nextDouble();

        System.out.print("Enter marks for Subject 2: ");
        double sub2 = sc.nextDouble();

        System.out.print("Enter marks for Subject 3: ");
        double sub3 = sc.nextDouble();

        // final Calculations of subjects
        double total = sub1 + sub2 + sub3;
        double average = total / 3;
        double percentage = (total / 300) * 100;

        // Output final results
        System.out.println("Total = " + total);
        System.out.println("Average = " + average);
        System.out.println("Percentage = " + percentage);
		
		// Grades for marks
        if (percentage >= 75) {
            System.out.println("Grade: Distinction");
        } else if (percentage >= 60) {
            System.out.println("Grade: Credit");
        } else if (percentage >= 50) {
            System.out.println("Grade: Pass");
        } else {
            System.out.println("Grade: Fail");
        }

        sc.close();
    }
}