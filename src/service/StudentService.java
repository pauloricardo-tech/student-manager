package service;

import dao.StudentDAO;
import model.Student;

import java.util.List;

public class StudentService {

    private StudentDAO dao = new StudentDAO();

    public List<Student> getAllStudents() {

        return dao.getAllStudents();

    }

    public void addStudent(int id,String name,int age) {

        if (dao.getStudentById(id) != null) {

            System.out.println("\nStudent ID already exists!\n");
            return;

        }

        if (name.trim().isEmpty()) {

            System.out.println("Name cannot be empty.");
            return;

        }

        if (age <= 0) {

            System.out.println("Age must be greater than zero.");
            return;

        }

        dao.insertStudent(id, name, age);
    }

    public void updateStudentAge(int id, int newAge) {

        if (dao.getStudentById(id) == null) {

            System.out.println("\nStudent ID not found!\n");
            return;

        }

        if (newAge <= 0) {

            System.out.println("Age must be greater than zero.");
            return;

        }

        dao.updateStudentAge(id, newAge);

    }

    public void deleteStudent(int id) {

        if (dao.getStudentById(id) == null) {

            System.out.println("\nStudent ID not found!\n");
            return;

        }

        dao.deleteStudent(id);
    }

    public Student getStudentById(int id) {

        return dao.getStudentById(id);
    }
}
