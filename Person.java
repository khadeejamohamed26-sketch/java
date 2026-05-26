import javax.swing.text.StyleContext.SmallAttributeSet;

public class Person {
    public String firstName;
    public String lastName;

    Person(String first, String last) {
        firstName = first;
        lastName = last;
    }

    void printName() {
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
    }

    public static void main(String[] args) {
        Person p1 = new Person("Khadeeja", "Mohamed");
        p1.printName();
    }

}
