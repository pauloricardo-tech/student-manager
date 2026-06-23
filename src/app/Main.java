package app;

import service.StudentService;
import model.Student;

import java.util.Scanner;
import java.util.List;

public class Main {

    public static void main(String[] args) {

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

            if (!scanner.hasNextInt()) {

                System.out.println("\nInvalid input\n");

                scanner.nextLine();

                continue;
            }

            option = scanner.nextInt();

            scanner.nextLine();

                switch (option) {

                    case 1:

                        List<Student> students = service.getAllStudents();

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

                        if (!scanner.hasNextInt()) {

                            System.out.println("\nInvalid input\n");

                            scanner.nextLine();

                            break;
                        }

                        int newId = scanner.nextInt();

                        scanner.nextLine();


                        System.out.println("Enter student name: ");
                        String name = scanner.nextLine();

                        System.out.println("Enter student age: ");

                        if (!scanner.hasNextInt()) {

                            System.out.println("\nInvalid input\n");

                            scanner.nextLine();

                            break;
                        }

                        int age = scanner.nextInt();
                        scanner.nextLine();


                        service.addStudent(newId, name, age);

                        break;

                    case 3:

                        System.out.println("Enter student ID: ");

                        if (!scanner.hasNextInt()) {

                            System.out.println("\nInvalid input\n");

                            scanner.nextLine();

                            break;
                        }

                        int updateId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println("Enter new age: ");

                        if (!scanner.hasNextInt()) {

                            System.out.println("\nInvalid input\n");

                            scanner.nextLine();

                            break;
                        }

                        int newAge = scanner.nextInt();
                        scanner.nextLine();

                        service.updateStudentAge(updateId, newAge);
                        break;

                    case 4:

                        System.out.println("Enter student ID: ");

                        if (!scanner.hasNextInt()) {

                            System.out.println("\nInvalid input\n");

                            scanner.nextLine();

                            break;
                        }

                        int deleteId = scanner.nextInt();

                        scanner.nextLine();

                        service.deleteStudent(deleteId);

                        break;

                    case 5:

                        System.out.println("Enter student ID: ");

                        if (!scanner.hasNextInt()) {

                            System.out.println("\nInvalid input\n");

                            scanner.nextLine();

                            break;
                        }

                        int searchId = scanner.nextInt();

                        scanner.nextLine();

                        Student student = service.getStudentById(searchId);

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

        } scanner.close();
    }
}