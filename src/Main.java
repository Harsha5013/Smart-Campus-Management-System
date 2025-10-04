import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        CourseCatalog catalog = new CourseCatalog();
        FeeManager feeManager = new FeeManager();
        Library library = new Library();
        Database db = new Database();

        // 1. Ask for user details
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Role (Student/Faculty/Admin): ");
        String role = sc.nextLine().trim();

        // 2. Create object based on role
        if (role.equalsIgnoreCase("Student")) {
            Student student = new Student(id, name);
            System.out.println("\nWelcome Student: " + student.name);

            // Example flow
            catalog.addCourse("C101", "Java Programming");
            student.showMenu();
            System.out.print("Enter the choice: ");
            String course = sc.nextLine();
            student.enrollCourse(course);

            System.out.print("Enter fee amount paid: ");
            double feeAmount = sc.nextDouble();
            feeManager.payFee(student.id, feeAmount);

            db.addStudent(student.id, student.name);

        } else if (role.equalsIgnoreCase("Faculty")) {
            Faculty faculty = new Faculty(id, name);
            System.out.println("\nWelcome Faculty: " + faculty.name);

            faculty.showMenu();
            // Add more faculty actions if needed

        } else if (role.equalsIgnoreCase("Admin")) {
            Admin admin = new Admin(id, name);
            System.out.println("\nWelcome Admin: " + admin.name);

            admin.showMenu();
            // Admin can add courses
            System.out.print("Enter course code to add: ");
            String code = sc.nextLine();
            System.out.print("Enter course name: ");
            String courseName = sc.nextLine();
            catalog.addCourse(code, courseName);

        } else {
            System.out.println("Invalid role!");
        }

        sc.close();
    }
}
