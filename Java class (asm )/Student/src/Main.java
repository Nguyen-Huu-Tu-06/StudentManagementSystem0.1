import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        do {
            try {
                System.out.println("\n===== STUDENT MANAGEMENT =====");
                System.out.println("1. Add Student");
                System.out.println("2. Display Students");
                System.out.println("3. Search Student");
                System.out.println("4. Edit Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Sort Students by Marks");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        manager.addStudent();
                        break;

                    case 2:
                        manager.displayAll();
                        break;

                    case 3:
                        System.out.print("Enter ID to search: ");
                        String idSearch = sc.nextLine();
                        Student s = manager.searchStudent(idSearch);
                        if (s != null) {
                            s.display();
                        } else {
                            System.out.println("Student not found!");
                        }
                        break;

                    case 4:
                        manager.editStudent();
                        break;

                    case 5:
                        manager.deleteStudent();
                        break;

                    case 6:
                        manager.sortStudent();
                        break;

                    case 0:
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Choice must be a number!");
            } catch (Exception e) {
                System.out.println("Unexpected error!");
            }

        } while (choice != 0);
    }
}