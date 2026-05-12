import java.util.Scanner;

public class PositiveCounter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number;
        int count = 0;

        do {
            System.out.print("Enter a number: ");
            number = sc.nextInt();

            if (number >= 0) {
                count++;
            }

        } while (number >= 0);

        System.out.println("You entered " + count + " positive numbers.");

        sc.close();
    }
}