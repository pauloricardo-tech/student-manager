package dao;

import database.DataBaseConnection;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class StudentDAO {

    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        try (Connection connection = DataBaseConnection.getConnection()) {

            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery("SELECT * FROM students");

            while (resultSet.next()) {

                int studentId =
                        resultSet.getInt("id");

                String studentName =
                        resultSet.getString("name");

                int studentAge =
                        resultSet.getInt("age");

                Student student = new Student(studentId, studentName, studentAge);

                students.add(student);

            }

            return students;

        } catch (SQLException e) {
            System.out.println("[ERROR] Database operation failed!");
            e.printStackTrace();

            return students;

        }
    }

    public void deleteStudent(int id) {

        try (Connection connection = DataBaseConnection.getConnection()) {

            PreparedStatement statement = connection.prepareStatement("DELETE FROM students WHERE id = ?");

            statement.setInt(1, id);

            statement.executeUpdate();

            System.out.println("\n[SUCCESS] Student deleted successfully!");

        } catch (SQLException e) {
            System.out.println("[ERROR] Database operation failed!");
            e.printStackTrace();
        }
    }

    public void updateStudentAge(int id, int newAge) {

        try (Connection connection = DataBaseConnection.getConnection()) {

            PreparedStatement statement = connection.prepareStatement("UPDATE students SET age = ? WHERE id = ?");

            statement.setInt(1, newAge);
            statement.setInt(2, id);

            statement.executeUpdate();

            System.out.println("\n[SUCCESS] Student updated successfully!");

        } catch (SQLException e) {
            System.out.println("[ERROR] Database operation failed!");
            e.printStackTrace();
        }
    }

    public  void insertStudent(int id, String name, int age) {

        try (Connection connection = DataBaseConnection.getConnection()) {

            PreparedStatement statement = connection.prepareStatement("INSERT INTO students (id, name, age) VALUES (?, ?, ?)");

            statement.setInt(1, id);
            statement.setString(2, name);
            statement.setInt(3, age);

            statement.executeUpdate();

            System.out.println("\n[SUCCESS] Student inserted successfully!");

        } catch (SQLException e) {
            System.out.println("[ERROR] Database operation failed!");
            e.printStackTrace();
        }
    }

    public Student getStudentById(int id) {

        try (Connection connection = DataBaseConnection.getConnection()) {

            PreparedStatement statement = connection.prepareStatement("SELECT * FROM students WHERE id = ?");

            statement.setInt(1, id);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                int studentId = resultSet.getInt("id");
                String studentName = resultSet.getString("name");
                int studentAge = resultSet.getInt("age");

                return new Student(studentId, studentName, studentAge);

            }

        } catch (SQLException e) {
            System.out.println("[ERROR] Database operation failed!");
            e.printStackTrace();
        }

        return null;
    }
}
