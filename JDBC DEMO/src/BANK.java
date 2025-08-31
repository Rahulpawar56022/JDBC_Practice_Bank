import java.sql.*;
import java.util.Scanner;

public class BANK {
    private static final String url="jdbc:mysql://127.0.0.1:3306/bank";
    private static final String username="root";
    private static final String password="Admin@123";
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection connection= DriverManager.getConnection(url,username,password);
            String credit_quary="UPDATE account SET balance =balance + ? WHERE acc_number=?";
            String debit_quary="UPDATE account SET balance =balance- ? WHERE acc_number=?";
            PreparedStatement creditPreparedstatement=connection.prepareStatement(credit_quary);
            PreparedStatement debitpreparedstatement=connection.prepareStatement(debit_quary);
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter 1 for credit amount and 2 for debit amount :");
            int choice=sc.nextInt();
            if(choice==1){
                System.out.print("Enter Account number : ");
                int acc_number=sc.nextInt();
                System.out.print("Enter amount to credit : ");
                double amount=sc.nextDouble();
                creditPreparedstatement.setInt(2,acc_number);
                creditPreparedstatement.setDouble(1,amount);
                creditPreparedstatement.executeUpdate();
            } else if (choice==2) {
                System.out.print("Enter Account number : ");
                int acc_number=sc.nextInt();
                System.out.print("Enter amount to debit : ");
                double amount=sc.nextDouble();
                if(isSufiicient(connection,acc_number,amount)){
                    debitpreparedstatement.setDouble(1,amount);
                    debitpreparedstatement.setInt(2,acc_number);
                    debitpreparedstatement.executeUpdate();
                }
                else {
                    System.out.println("Insufficient balance");
                }

            }
            else {
                System.out.println("invalid option!!! select correct option");
            }
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }

    }

    public static boolean isSufiicient(Connection connection, int Account_number, double amount) {
        try {
            String query = "SELECT BALANCE FROM ACCOUNT WHERE acc_number=?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, Account_number);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                double current_balance = resultSet.getDouble("balance");
                if (amount > current_balance) {
                    return false;
                }

            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return true;
    }
}
