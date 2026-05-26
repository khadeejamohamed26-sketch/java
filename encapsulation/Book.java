public class Book {
    // private variable
    private String title;
    private String author;

    // setter method
    public void setTitle(String title) {
        // validation
        if (!title.isEmpty()) {
            this.title = title;

        } else {
            System.out.println("Cannot Be Null");
        }

    }

    // getter method
    public String getTitle() {
        return title;
    }

    public void setAuthor(String author) {
        if (!author.isEmpty()) {
            this.author = author;
        } else {
            System.out.println("Cannot Be Null");

        }
    }

    public String getAuthor() {
        return author;
    }

}