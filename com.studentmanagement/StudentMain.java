import java.util.Scanner;

public class StudentMain {
    public static void main(String[] args) {

        StudentService service = new StudentService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Sort By Name");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    service.addStudent(new Student(id, name, age));
                    break;

                case 2:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Name: ");
                    String nName = sc.nextLine();
                    System.out.print("New Age: ");
                    int nAge = sc.nextInt();
                    service.updateStudent(uid, nName, nAge);
                    break;

                case 3:
                    System.out.print("Enter ID to remove: ");
                    int rid = sc.nextInt();
                    service.removeStudent(rid);
                    break;

                case 4:
                    System.out.print("Enter ID to search: ");
                    int sid = sc.nextInt();
                    Student s = service.searchStudent(sid);
                    System.out.println(s != null ? s : "Not found!");
                    break;

                case 5:
                    service.displayAll();
                    break;

                case 6:
                    service.sortByName();
                    break;

                case 7:
                    System.out.println("Thanks for using!");
                    return;
            }
        }
    }
}

