package Database;

import java.sql.*;
import java.util.Scanner;

public class DBConnection {
    // connect to mysql database

    private static Connection connection;

    // Static block to initialize the connection
    static {
        try {
            System.out.println("Making db connection");
            // Register JDBC driver (optional for newer JDBC versions)
           connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/march2025", "root", "Laxmi3918$"
            );
            System.out.println("Connected to database successfully");
        } catch (Exception e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
    }


        public static void selectQuery () throws SQLException {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select department_id, dept_name, dept_head from department");
            //statement.executeQuery("select * from Employee");
            System.out.println("Department_id \t dept_name \tdept_head");
            while (resultSet.next()) {
                System.out.println(resultSet.getInt("department_id") + "\t");
                System.out.println(resultSet.getString("dept_name") + "\t");
                System.out.println(resultSet.getString("dept_head") + "\t");
            }
        }
        public static void deleteQuery() throws SQLException {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter id of department");
            Integer id = sc.nextInt();
            PreparedStatement preparedStatement =
                    connection.prepareStatement("delete from department where department_id = ?");
            preparedStatement.setInt(1, id);
            int noOfRowsAffected = preparedStatement.executeUpdate();
            if (noOfRowsAffected > 0) {
                System.out.println("Department deleted successfully");
            } else {
                System.out.println("Department not deleted successfully");
            }
        }
        public static void insertQuery() throws SQLException{
            PreparedStatement pstmt = connection.prepareStatement(
                    "INSERT INTO DEPARTMANT(DEPT_NAME, DEPT_HEAD) VALUES (?, ?)"
            ) ;
            pstmt.setString(2, "Binod Shrestha");
            pstmt.setString(1, "Biology");
            int noOfRowsAffected = pstmt.executeUpdate();
            if (noOfRowsAffected > 0) {
                System.out.println("Department saved successfully");
            } else {
                System.out.println("Failure to save the Department");
            }
        }

        public static void updateQuery() throws SQLException{
        PreparedStatement pstmt = connection.prepareStatement(
           "UPDATE DEPARTMENT set DEPT_HEAD=? where DEPARTMENT_ID =?"
        );
        pstmt.setString(1, "Bishal Shrestha");
        pstmt.setInt(2, 1);
        int noOfRowsAffected = pstmt.executeUpdate();
            if (noOfRowsAffected > 0) {
                System.out.println("Department head upadted successfully");
            } else {
                System.out.println("Failure to update the Department head");
            }
        }
//        preparedstatement is used when there is data that needs to be entered
//            whereas statement statement is used when you don't need any data'

//        public static void dropQuery2() throws SQLException{
//        Statement statement = connection.createStatement();
//  --
//        statement.execute("DROP TABLE Account");
//        System.out.println("Account table deleted successfully");
//    --lets do a boolean one
//    boolean success =  statement.execute("DROP TABLE Account");
//    System.out.println(success)
//    if (success)  {
//        System.out.println("Account table deleted successfully");
//    }else{
//        //  System.out.println("Error couldn't delete the ")
//        }


        public static void main(String[]args) throws SQLException{
           selectQuery();
//            deleteQuery();
//            insertQuery();
//

        }
    }

