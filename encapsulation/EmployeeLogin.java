public class EmployeeLogin {
    private String employeeId;
    private String password;
    private int accessLevel;

    EmployeeLogin(String id, String pass, int access){
        employeeId= id;
        password = pass;
        accessLevel = access;

    }
    public String getEmployeeId() {
        return employeeId;
    }
    public int getAccessLevel() {
        return accessLevel;
    }
    public void setAccessLevel(int accessLevel) {
        if(accessLevel >= 1 && accessLevel <= 3){
            this.accessLevel = accessLevel;

        }else{
            System.out.println("Invalid access level");
        }
        
    }
    public boolean verifyPassword(String inputPass){
        return password.equals(inputPass);
    }

    public void getAccessInfo(){
        if(accessLevel==1){
            System.out.println( "Basic Access");
        }
        else if(accessLevel == 2){
            System.out.println("Admin Access");

        }
        else{
            System.out.println("Super Admin Access");
        }

    }
    

}
