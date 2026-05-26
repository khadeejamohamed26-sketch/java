public class BookApp {
    // main method
    public static void main(String[] args) {
        // object
        Book book1 = new Book();

        // assing the values
        book1.setTitle("Madolduwa");
        book1.setAuthor("JK Rowling");

        // call the methods
        System.out.println("Title is:" + book1.getTitle());
        System.out.println("Auhtor is:" + book1.getAuthor());

        // try by sending null value too

    }
}
