class JavaApplication {
	public static void execution() {
		
		Student.city = "Jalandhar";
		Student.state = "Punjab";
		Student.country = "India";

		Student student1 = new Student();
		System.out.println("student1 : " +student1);
		student1.id = 1;
		student1.name = "Raja";
		student1.mailId = "raja@gmail.com";
		student1.contactNumber = 9876543210L;
		student1.displayStudentDetails();
		
/*
        Employee.company = "TCS";
        Employee.branch = "IT";
        Employee.dept = "Development";
        Employee.country = "India";

        Employee e1 = new Employee();
        e1.name = "Amulya";
        e1.designation = "Engineer";
        e1.salary = 50000;
        e1.city = "Hyderabad";

        Employee e2 = new Employee();
        e2.name = "Rahul";
        e2.designation = "Analyst";
        e2.salary = 45000;
        e2.city = "Bangalore";

        Employee e3 = new Employee();
        e3.name = "Sneha";
        e3.designation = "Tester";
        e3.salary = 40000;
        e3.city = "Chennai";

        Employee e4 = new Employee();
        e4.name = "Arjun";
        e4.designation = "Consultant";
        e4.salary = 48000;
        e4.city = "Pune";

        e1.entry();
        e1.login();
        e1.task();
        e1.displayEmployeeDetails();
        e1.logout();
        e1.exit();
        */

/*
        System.out.println(Members.sv);
        Members.sm();
        Members members = new Members();
        System.out.println(members.nsv);
        members.nsm();
        */
  
//Test t1 = new Test();
//Test t2 = new Test();


    }
}

