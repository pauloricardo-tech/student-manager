package app;

import service.StudentService;
import dao.StudentDAO;
import model.Student;
import java.util.Scanner;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        StudentService service = new StudentService();

        Scanner scanner = new Scanner(System.in);

        int option = 0;

        while (option != 6) {

            System.out.println("===== STUDENT MANAGER =====");
            System.out.println("1 - Show Students");
            System.out.println("2 - Add Student");
            System.out.println("3 - Update Student Age");
            System.out.println("4 - Delete Student");
            System.out.println("5 - Find Student by ID");
            System.out.println("6 - Exit");

            System.out.print("\nChoice: ");

            option = scanner.nextInt();

            scanner.nextLine();

            try {

                switch (option) {

                    case 1:

                        List<Student> students = dao.getAllStudents();

                        System.out.println("\n===== STUDENTS =====\n");

                        for (Student student : students) {

                            System.out.println("ID: " + student.getId());
                            System.out.println("Name: " + student.getName());
                            System.out.println("Age: " + student.getAge());
                            System.out.println();

                        }

                        break;

                    case 2:

                        System.out.println("Enter student ID: ");
                        int newId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println("Enter student name: ");
                        String name = scanner.nextLine();

                        System.out.println("Enter student age: ");
                        int age = scanner.nextInt();

                        service.addStudent(newId, name, age);

                        break;

                    case 3:

                        System.out.println("Enter student ID: ");
                        int updateId = scanner.nextInt();

                        System.out.println("Enter new age: ");
                        int newAge = scanner.nextInt();

                        service.updateStudentAge(updateId, newAge);
                        break;

                    case 4:

                        System.out.println("Enter student ID: ");
                        int deleteId = scanner.nextInt();

                        service.deleteStudent(deleteId);

                        break;

                    case 5:

                        System.out.println("Enter student ID: ");
                        int searchId = scanner.nextInt();

                        Student student = dao.getStudentById(searchId);

                        if (student != null) {

                            System.out.println("\n===== STUDENT =====\n");

                            System.out.println("ID: " + student.getId());
                            System.out.println("Name: " + student.getName());
                            System.out.println("Age: " + student.getAge());

                        } else {

                            System.out.println("\nStudent not found");
                        }

                        break;

                    case 6:

                        System.out.println("Program finished.");
                        break;

                    default:

                        System.out.println("Invalid option.");

                }

            } catch (Exception e) {

                System.out.println("[ERROR] Connection failed");
                e.printStackTrace();
            }
        } scanner.close();
    }
}