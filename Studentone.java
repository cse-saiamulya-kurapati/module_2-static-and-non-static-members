class Student{
	int id;
	String name;
	String mailId;
	Long contactNumber;
	Student(int id,String name,String mailId,long contactNumber) {
		this.is = id;
		this.name = name;
		this.mailId = mailId;
		this.contactNumber = contactNumber;
	}
	static String city;
	static String state;
	static String country;
	static{
		city = "Banglore";
		state = "Karnataka";
		country = "India";

	}
	public void displayStudentDetails() {
		System.out.println("Student Details");
		System.out.println("----------------");
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("mailId: "+mailId);
		System.out.println("contactNumber: "+contactNumber);
		System.out.println("city: "+city);
		System.out.println("state: "+state);
		System.out.println("Country" +country);

	}
}



