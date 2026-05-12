class StudentResult {

    int studentId;
    String studentName;
    double mathMark;
    double scienceMark;
    double englishMark;

    StudentResult(int id, String name, double math, double science, double eng) {

        studentId = id;
        studentName = name;
        mathMark = math;
        scienceMark = science;
        englishMark = eng;
    }

    double calculateAverage() {

        double total = mathMark + scienceMark + englishMark;
        return total / 3;
    }

    String getGrade() {

        double average = calculateAverage();

        if (average >= 75) {
            return "Grade is A";
        }
        else if (average >= 65) {
            return "Grade is B";
        }
        else if (average >= 50) {
            return "Grade is C";
        }
        else if (average >= 35) {
            return "Grade is S";
        }
        else {
            return "Grade is F";
        }
    }

    void updateMark(String subject, double newMark) {

        if (subject.equalsIgnoreCase("math")) {
            mathMark = newMark;
        }
        else if (subject.equalsIgnoreCase("science")) {
            scienceMark = newMark;
        }
        else if (subject.equalsIgnoreCase("english")) {
            englishMark = newMark;
        }
        else {
            System.out.println("Invalid subject name.");
        }
    }

    String getResultSheet() {

        return " Student ID: " + studentId +
               " Student Name: " + studentName +
               " Math Mark: " + mathMark +
               " Science Mark: " + scienceMark +
               " English Mark: " + englishMark +
               " Average: " + calculateAverage() +
               " Grade: " + getGrade();
    }

    public static void main(String[] args) {

        StudentResult result1 = new StudentResult(101, "Mark", 80.0, 75.0, 62.0);
        StudentResult result2 = new StudentResult(102, "Lesly", 100.0, 92.0, 89.0);

        result1.updateMark("English", 75.0);
        result2.updateMark("History", 63.0);

        System.out.println(result1.getResultSheet());
        System.out.println();
        System.out.println(result2.getResultSheet());
    }
}