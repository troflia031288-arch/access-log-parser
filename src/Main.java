package main.java.office;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {


    public static void createDB() {
        try (Connection con = DriverManager.getConnection("jdbc:h2:.\\Office")) {
            Statement stm = con.createStatement();
            stm.executeUpdate("DROP TABLE IF EXISTS Department");
            stm.executeUpdate("CREATE TABLE Department(ID INT PRIMARY KEY, NAME VARCHAR(255))");
            stm.executeUpdate("INSERT INTO Department VALUES(1,'Accounting')");
            stm.executeUpdate("INSERT INTO Department VALUES(2,'IT')");
            stm.executeUpdate("INSERT INTO Department VALUES(3,'HR')");

            stm.executeUpdate("DROP TABLE IF EXISTS Employee");
            stm.executeUpdate("CREATE TABLE Employee(ID INT PRIMARY KEY, NAME VARCHAR(255), DepartmentID INT)");
            stm.executeUpdate("INSERT INTO Employee VALUES(1,'Pete',1)");
            stm.executeUpdate("INSERT INTO Employee VALUES(2,'Ann',1)");
            stm.executeUpdate("INSERT INTO Employee VALUES(3,'Liz',2)");
            stm.executeUpdate("INSERT INTO Employee VALUES(4,'Tom',2)");
            stm.executeUpdate("INSERT INTO Employee VALUES(5,'Todd',3)");

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void deleteDepartment(int departmentId) {
        try (Connection con = DriverManager.getConnection("jdbc:h2:.\\Office")) {
            String deleteEmployeesQuery = "DELETE FROM Employee WHERE DepartmentID = ?";
            PreparedStatement deleteEmployeesStmt = con.prepareStatement(deleteEmployeesQuery);
            deleteEmployeesStmt.setInt(1, departmentId);
            deleteEmployeesStmt.executeUpdate();

            String deleteDepartmentQuery = "DELETE FROM Department WHERE ID = ?";
            PreparedStatement deleteDepartmentStmt = con.prepareStatement(deleteDepartmentQuery);
            deleteDepartmentStmt.setInt(1, departmentId);
            deleteDepartmentStmt.executeUpdate();

            System.out.println("Отдел с ID " + departmentId + " и все его сотрудники были удалены.");
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void checkEmployeeTable() {
        try (Connection con = DriverManager.getConnection("jdbc:h2:.\\Office")) {
            String selectQuery = "SELECT * FROM Employee";
            PreparedStatement selectStmt = con.prepareStatement(selectQuery);
            ResultSet rs = selectStmt.executeQuery();

            System.out.println("Содержимое таблицы Employee:");
            while (rs.next()) {
                int id = rs.getInt("ID");
                String name = rs.getString("NAME");
                int departmentId = rs.getInt("DepartmentID");
                System.out.println("ID: " + id + ", Name: " + name + ", DepartmentID: " + departmentId);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        createDB();
        deleteDepartment(2);
        checkEmployeeTable();
    }
}