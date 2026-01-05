class Employee{
	String id;
	String name;
	String mailid;
	String aadhar;
    String pan;
    String dateofbirth;
    String gender;
    int age;
    String maritalstatus;
    
    static String company;
    static String branch;
    static String dept;
    static String country;

    String city;
    String reportingmanager;
    String designation;
    double salary;
    String role;
    double incentive;
    String uan;
    double experience;
    
	
void displayEmployeeDetails() {
	System.out.println("Employee details " +name+ "  " +designation+ "  " +mailid+ "  " +salary);
}
void entry() {
	System.out.println("Entry");
}
void login() {
	System.out.println("Login");
}
void shortBreak() {
	System.out.println("Shorbreak");
}
void task() {
	System.out.println("Given task");
}
void update() {
	System.out.println("Update of employee: ");
}
void meeting(){
	System.out.println("Meeting");
}
void reversekt(){
	System.out.println("reversekt");
}
void longBreak() {
	System.out.println("longbreak");
}
void logout() {
	System.out.println("Loggin off");
}
void exit(){
	System.out.println("exit");
}

}