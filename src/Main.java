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

    public static void updateEmployeeDepartment() {
        try (Connection con = DriverManager.getConnection("jdbc:h2:.\\Office")) {
            String selectQuery = "SELECT ID FROM Employee WHERE NAME = ?";
            PreparedStatement selectStmt = con.prepareStatement(selectQuery);
            selectStmt.setString(1, "Ann");
            ResultSet rs = selectStmt.executeQuery();

            if (rs.next()) {
                int annId = rs.getInt("ID");
                String updateQuery = "UPDATE Employee SET DepartmentID = ? WHERE ID = ?";
                PreparedStatement updateStmt = con.prepareStatement(updateQuery);
                updateStmt.setInt(1, 3);
                updateStmt.setInt(2, annId);
                updateStmt.executeUpdate();
                System.out.println("Департамент сотрудника Ann изменен на HR.");
            } else {
                System.out.println("Сотрудник с именем Ann не найден или их несколько.");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void correctEmployeeNames() {
        try (Connection con = DriverManager.getConnection("jdbc:h2:.\\Office")) {
            String selectQuery = "SELECT ID, NAME FROM Employee";
            PreparedStatement selectStmt = con.prepareStatement(selectQuery);
            ResultSet rs = selectStmt.executeQuery();

            int correctedNamesCount = 0;

            while (rs.next()) {
                int id = rs.getInt("ID");
                String name = rs.getString("NAME");

                if (Character.isLowerCase(name.charAt(0))) {
                    String correctedName = Character.toUpperCase(name.charAt(0)) + name.substring(1);
                    String updateQuery = "UPDATE Employee SET NAME = ? WHERE ID = ?";
                    PreparedStatement updateStmt = con.prepareStatement(updateQuery);
                    updateStmt.setString(1, correctedName);
                    updateStmt.setInt(2, id);
                    updateStmt.executeUpdate();
                    correctedNamesCount++;
                }
            }
            System.out.println("Количество исправленных имён: " + correctedNamesCount);
        } catch (SQLException e) {System.out.println(e);
        }
    }

    public static void countITDepartmentEmployees() {
        try (Connection con = DriverManager.getConnection("jdbc:h2:.\\Office")) {
            String countQuery = "SELECT COUNT(*) AS count FROM Employee WHERE DepartmentID = ?";
            PreparedStatement countStmt = con.prepareStatement(countQuery);
            countStmt.setInt(1, 2);
            ResultSet rs = countStmt.executeQuery();

            if (rs.next()) {
                int itCount = rs.getInt("count");
                System.out.println("Количество сотрудников в IT-отделе: " + itCount);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        createDB();
        updateEmployeeDepartment();
        correctEmployeeNames();
        countITDepartmentEmployees();
    }
}