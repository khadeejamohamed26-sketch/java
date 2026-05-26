public class Teacher {
    private String name;
    private String subject;

    public void setName(String name) {
        this.name = name;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getName() {
        return name;
    }

    public String getSubject() {
        return subject;
    }

    public static void main(String[] args) {
        Teacher t1 = new Teacher();

        t1.setName("Ella");
        t1.setSubject("Advanced Maths");

        System.out.println(t1.getName());
        System.out.println(t1.getSubject());
    }
}
