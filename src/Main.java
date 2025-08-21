import javax.swing.plaf.nimbus.State;
import javax.xml.stream.events.StartElement;
import java.sql.*;
import java.util.Scanner;

public class Main {

    private static final String url = "jdbc:mysql://localhost:3306/lenden";
    //private static final String url = "jdbc:mysql://localhost:3306/mydb";
    private static final String username = "root";
    private static final String password = "sahilakhtar@321";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

                         // DATA RETRIEVE QUERY
//        try {
//            Connection connection = DriverManager.getConnection(url, username, password);
//            Statement statement = connection.createStatement();
//            String query = "select * from students";
//
//            ResultSet resultSet = statement.executeQuery(query);
//
//            while(resultSet.next()){
//                int id = resultSet.getInt("id");
//                String name = resultSet.getString("name");
//                int age = resultSet.getInt("age");
//                double marks = resultSet.getDouble("marks");
//
//                System.out.println("ID: "+ id);
//                System.out.println("NAME: "+ name);
//                System.out.println("AGE: "+ age);
//                System.out.println("MARKS: "+ marks);
//            }
//        }
//        catch(SQLException e){
//            System.out.println(e.getMessage());
//        }


                            // UPDATE QUERY
//        try{
//            Connection connection = DriverManager.getConnection(url, username, password);
//            Statement statement = connection.createStatement();
//            String query = String.format("UPDATE Students SET marks = %f WHERE id = %d",85.0, 2);
//
//            int rowsAffected = statement.executeUpdate(query);
//
//            if(rowsAffected>0){
//                System.out.println("Data Updated successfully!");
//            }
//            else{
//                System.out.println("Data Not Updated!");
//            }
//        }
//        catch(SQLException e){
//            System.out.println(e.getMessage());
//        }


                            // DELETE QUERY
//        try{
//            Connection connection = DriverManager.getConnection(url, username, password);
//            Statement statement = connection.createStatement();
//            String query = "DELETE FROM students WHERE ID = 2";
//
//            int rowsAffected = statement.executeUpdate(query);
//
//            if(rowsAffected>0){
//                System.out.println("Deleted successfully!");
//            }
//            else{
//                System.out.println("Not Deleted!");
//            }
//        }
//        catch(SQLException e){
//            System.out.println(e.getMessage());
//        }


                              // PREPARED STATEMENT
//        try{
//            Connection connection = DriverManager.getConnection(url, username, password);
//            String query = "INSERT INTO students(name, age, marks) VALUES(?, ?, ?)";
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//
//            preparedStatement.setString(1, "Ankita");
//            preparedStatement.setInt(2, 25);
//            preparedStatement.setDouble(3, 84.7);
//
//            int rowsAffected = preparedStatement.executeUpdate();
//
//            if(rowsAffected>0){
//                System.out.println("Data Inserted successfully!");
//            }
//            else{
//                System.out.println("Data Not Inserted!");
//            }
//        }
//        catch(SQLException e){
//            System.out.println(e.getMessage());
//        }


                            // PREPARED STATEMENT (RETRIEVE)
//        try{
//            Connection connection = DriverManager.getConnection(url, username, password);
//            String query = "SELECT marks FROM students WHERE id = ?";
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//
//            preparedStatement.setInt(1, 1);
//            ResultSet resultSet = preparedStatement.executeQuery();
//
//            if(resultSet.next()){
//                double marks = resultSet.getDouble("marks");
//                System.out.println("Marks: "+marks);
//            }
//            else{
//                System.out.println("Marks not found!!");
//            }
//
//        }
//        catch(SQLException e){
//            System.out.println(e.getMessage());
//        }

                               // PREPARED STATEMENT (UPDATE)
//        try{
//            Connection connection = DriverManager.getConnection(url, username, password);
//            String query = "UPDATE students SET marks = ? WHERE id = ?";
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//
//            preparedStatement.setDouble(1, 87.5);
//            preparedStatement.setInt(2, 4);
//
//            int rowsAffected = preparedStatement.executeUpdate();
//
//            if(rowsAffected>0){
//            System.out.println("Data Updated successfully!");
//        }
//        else{
//            System.out.println("Data Not Updated!");
//        }
//    }
//        catch(SQLException e){
//            System.out.println(e.getMessage());
//        }

                       // PREPARED STATEMENT (DELETE)
//        try{
//            Connection connection = DriverManager.getConnection(url, username, password);
//            String query = "DELETE FROM students WHERE id = ?";
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//
//            preparedStatement.setInt(1, 3);
//
//            int rowsAffected = preparedStatement.executeUpdate();
//
//            if(rowsAffected>0){
//                System.out.println("Data Updated successfully!");
//            }
//            else{
//                System.out.println("Data Not Updated!");
//            }
//        }
//        catch(SQLException e){
//            System.out.println(e.getMessage());
//        }

                              // BATCH PROCESSING
//        try{
//            Connection connection = DriverManager.getConnection(url, username, password);
//            Statement statement = connection.createStatement();
//            Scanner scanner = new Scanner(System.in);
//            while(true){
//                System.out.print("Enter name: ");
//                String name = scanner.next();
//                System.out.print("Enter age: ");
//                int age = scanner.nextInt();
//                System.out.print("Enter marks: ");
//                double marks = scanner.nextDouble();
//
//                System.out.print("Enter more Data(Y/N): ");
//                String choice = scanner.next();
//                String query = String.format("INSERT INTO students(name, age, marks) VALUES('%s', %d, %f)", name, age, marks);
//                statement.addBatch(query);
//                if(choice.toUpperCase().equals("N")){
//                    break;
//                }
//            }
//            int[] arr = statement.executeBatch();
//            for(int i=0; i<arr.length; i++){
//                if(arr[i]==0){
//                    System.out.println("Query: "+i+" not executed successfully!!");
//                }
//            }
//    }
//        catch(SQLException e){
//            System.out.println(e.getMessage());
//        }

                      // PREPARED STATEMENT (BATCH PROCESSING)
//        try{
//            Connection connection = DriverManager.getConnection(url, username, password);
//            String query = ("INSERT INTO students(name, age, marks) VALUES(?, ?, ?)");
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//            Scanner scanner = new Scanner(System.in);
//            while(true){
//                System.out.print("Enter name: ");
//                String name = scanner.next();
//                System.out.print("Enter age: ");
//                int age = scanner.nextInt();
//                System.out.print("Enter marks: ");
//                double marks = scanner.nextDouble();
//
//                System.out.print("Enter more Data(Y/N): ");
//                String choice = scanner.next();
//
//                preparedStatement.setString(1, name);
//                preparedStatement.setInt(2, age);
//                preparedStatement.setDouble(3, marks);
//
//                preparedStatement.addBatch();
//                if(choice.toUpperCase().equals("N")){
//                    break;
//                }
//            }
//            int[] arr = preparedStatement.executeBatch();
//            for(int i=0; i<arr.length; i++){
//                if(arr[i]==0){
//                    System.out.println("Query: "+i+" not executed successfully!!");
//                }
//            }
//    }
//        catch(SQLException e){
//            System.out.println(e.getMessage());
//        }

                             // TRANSACTION HANDLING
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(false);
            String debit_query = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
            String credit_query = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

            PreparedStatement debitPreparedStatement = connection.prepareStatement(debit_query);
            PreparedStatement creditPreparedStatement = connection.prepareStatement(credit_query);

            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter Account Number: ");
            int account_number = scanner.nextInt();
            System.out.println("Enter Amount: ");
            double amount = scanner.nextDouble();

            debitPreparedStatement.setDouble(1, amount);
            debitPreparedStatement.setInt(2, account_number);
            creditPreparedStatement.setDouble(1, amount);
            creditPreparedStatement.setInt(2, 102);

            debitPreparedStatement.executeUpdate();
            creditPreparedStatement.executeUpdate();

            if(isSufficient(connection, account_number, amount)){
                connection.commit();
                System.out.println("Transaction successfull");
            }
            else{
                connection.rollback();
                System.out.println("Transaction Failed!!");
            }
            debitPreparedStatement.close();
            creditPreparedStatement.close();
            scanner.close();
            connection.close();


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }


    }

    static boolean isSufficient(Connection connection, int account_number, double amount) {
        try {
            String query = "SELECT balance FROM accounts WHERE account_number = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, account_number);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                double current_balance = resultSet.getDouble("balance");
                if (amount > current_balance) {
                    return false;
                } else {
                    return true;
                }
            }
            resultSet.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }
}
