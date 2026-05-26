class User {
    private String username;
    private String password;

    User() {
        username = "Unknown";
        password = "default123";
    }

    User(String name, String pass) {
        username = name;
        setPassword(pass);
    }

    public void setPassword(String password) {
        if (password.length() >= 8) {
            this.password = password;
        } else {
            System.out.println("Weak password");
        }
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }
}

public class TestUser {

    public static void main(String[] args) {

        User u1 = new User();

        u1.setUsername("YAYA");
        u1.setPassword("123ABCLo");

        System.out.println("The password is: " + u1.getPassword());
        System.out.println("The username is: " + u1.getUsername());
    }
}