public class Pattern {
    public static void main(String[] args) {
        // next part is to make sure the numbers start at 1 and max number is 5 and it adds by 1 each time
        for (int i = 1; i <= 5; i++) {          
            // next part is to add 1 to each number in the row but make it less than max i. print 1 to i.
            for (int j = 1; j <= i; j++) {      
                System.out.print(j);
            }

            System.out.println(); // move to next line
        }
    }
}