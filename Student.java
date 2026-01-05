import java.util.*;

class Student {

    int id;
    String name;
    long contactNo;

    static Student s;
    static Scanner sc = new Scanner(System.in);

    static void operation() {

        int choice;

        do {
            System.out.println("\n1.Create  2.Insert  3.Read  4.Update  5.Delete  6.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    s = new Student();
                    System.out.println("Student created");
                    break;

                case 2:
                    if (s == null) {
                        System.out.println("Create student first");
                        break;
                    }
                    System.out.print("Id: ");
                    s.id = sc.nextInt();
                    System.out.print("Name: ");
                    s.name = sc.next();
                    System.out.print("Contact: ");
                    s.contactNo = sc.nextLong();
                    System.out.println("Inserted");
                    break;

                case 3:
                    if (s == null) {
                        System.out.println("Create student first");
                        break;
                    }
                    System.out.println(s.id + " " + s.name + " " + s.contactNo);
                    break;

                case 4:
                    if (s == null) {
                        System.out.println("Create student first");
                        break;
                    }
                    System.out.print("New contact: ");
                    s.contactNo = sc.nextLong();
                    System.out.println("Updated");
                    break;

                case 5:
                    s = null;
                    System.out.println("Deleted");
                    break;

                case 6:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);
    }
}
