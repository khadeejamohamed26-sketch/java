class LibraryBook {

    int bookId;
    String title;
    String author;
    int totalCopies;
    int borrowedCopies;

    LibraryBook() {

        bookId = 101;
        title = "Harry Potter";
        author = "J.K Rowling";
        totalCopies = 20;
        borrowedCopies = 2;
    }

    LibraryBook(int id, String name, String aut, int total) {
        bookId = id;
        title = name;
        author = aut;
        totalCopies = total;
        borrowedCopies = 0;
    }

    String borrowBook(int count) {
        int availableCopies = totalCopies - borrowedCopies;
        if (count <= availableCopies) {
            borrowedCopies = borrowedCopies + count;
            return "Successfully borrowed " + count +
                   " copy/copies. Remaining: " +
                   (totalCopies - borrowedCopies);
        }
        else {
            return "Only " + availableCopies +
                   " copy/copies available.";
        }
    }
    void returnBook(int count) {
        if (count <= borrowedCopies) {
            borrowedCopies = borrowedCopies - count;
            System.out.println("Book copy/copies returned.");
        }
        else {
            System.out.println("Return count exceeds borrowed copies.");
        }
    }

    int getAvailableCopies() {
        return totalCopies - borrowedCopies;
    }
    String getBookInfo(String shelf) {

        return "Book ID: " + bookId +
               "\nTitle: " + title +
               "\nAuthor: " + author +
               "\nTotal Copies: " + totalCopies +
               "\nBorrowed Copies: " + borrowedCopies +
               "\nShelf Location: " + shelf;
    }

    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook();
        LibraryBook book2 = new LibraryBook(102, "The Coworker", "Frieda McFadden", 12);

        System.out.println(book2.getBookInfo("A12"));
        System.out.println();
        System.out.println(book2.borrowBook(3));
        System.out.println(book2.getBookInfo("A12"));
        System.out.println();
        System.out.println(book2.borrowBook(15));
        System.out.println();
        book1.returnBook(2);
        System.out.println(book1.getBookInfo("B5"));
        System.out.println();
        System.out.println(book1.borrowBook(1));
        System.out.println(book1.getBookInfo("B5"));
    }
}