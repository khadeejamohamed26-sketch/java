public class Student {
    private String name;
    private int marks;

    public void setName(String name) {
        if (!name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Cannot Be Null");
        }
    }

    public void setMarks(int marks) {
        if (marks <= 100 && marks >= 0) {
            this.marks = marks;
        } else {
            System.out.println("Marks can only be between 0 and 100");
        }
    }

    public String getName() {
        return name;

    }

    public int getMarks() {
        return marks;
    }

    String calculateGrade() {
        if (marks >= 75) {
            return "A";
        } else if (marks >= 50) {
            return "B";
        } else {
            return "E";
        }
    }
}
