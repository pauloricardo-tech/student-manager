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

        String sql = "SELECT * FROM students";

        try (Connection connection = DataBaseConnection.getConnection();

            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {

                int studentId = resultSet.getInt("id");

                String studentName = resultSet.getString("name");

                int studentAge = resultSet.getInt("age");

                Student student = new Student(studentId, studentName, studentAge);

                students.add(student);

            }

        } catch (SQLException e) {
            System.out.println("[ERROR] Database operation failed!");
            e.printStackTrace();
        }

        return students;
    }

    public void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();

            PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            statement.executeUpdate();

            System.out.println("\n[SUCCESS] Student deleted successfully!");

        } catch (SQLException e) {
            System.out.println("[ERROR] Database operation failed!");
            e.printStackTrace();
        }
    }

    public void updateStudentAge(int id, int newAge) {

        String sql = "UPDATE students SET age = ? WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();

            PreparedStatement statement = connection.prepareStatement(sql)) {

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

        String sql = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";

        try (Connection connection = DataBaseConnection.getConnection();

            PreparedStatement statement = connection.prepareStatement(sql)) {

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

        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection connection = DataBaseConnection.getConnection();

             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    int studentId = resultSet.getInt("id");
                    String studentName = resultSet.getString("name");
                    int studentAge = resultSet.getInt("age");

                    return new Student(studentId, studentName, studentAge);

                }
            }

        } catch (SQLException e) {
            System.out.println("[ERROR] Database operation failed!");
            e.printStackTrace();
        }

        return null;
    }
}
