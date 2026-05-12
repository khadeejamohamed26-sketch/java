public class SkipMultiplesThree {
    public static void main(String[] args) {

        for (int i = 1; i <= 20; i++) {

            if (i % 3 == 0) {
                continue; // we are using it to skip multiples of 3
            }

            System.out.println(i);
        }
    }
}