public class StudentApp {
    public static void main(String[] args) {

        Student stud1 = new Student();
        Student stud2 = new Student();

        stud1.setName("Alice");
        stud1.setMarks(80);

        stud2.setName("Bob");
        stud2.setMarks(45);

        System.out.println("Student 1:");
        System.out.println("Name: " + stud1.getName());
        System.out.println("Marks: " + stud1.getMarks());
        System.out.println("Grade: " + stud1.calculateGrade());

        System.out.println("----------------");

        System.out.println("Student 2:");
        System.out.println("Name: " + stud2.getName());
        System.out.println("Marks: " + stud2.getMarks());
        System.out.println("Grade: " + stud2.calculateGrade());
    }
}