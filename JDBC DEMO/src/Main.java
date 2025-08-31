import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Queue;
import java.util.Scanner;

class Main{
    private static final String url="jdbc:mysql://127.0.0.1:3306/mydb";
    private static final String username="root";
    private static final String password="Admin@123";
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try {
            Connection connection= DriverManager.getConnection(url,username,password);
            String query="INSERT INTO STUDENT(name,age,marks) VALUES(?,?,?);";
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            Scanner scanner=new Scanner(System.in);
            while (true) {
                System.out.print("Enter name : ");
                String name = scanner.next();
                System.out.print("Enter age: ");
                int age = scanner.nextInt();
                System.out.print("Enter marks: ");
                double marks = scanner.nextDouble();
                preparedStatement.setString(1, name);
                preparedStatement.setInt(2, age);
                preparedStatement.setDouble(3, marks);
                preparedStatement.addBatch();
                System.out.print("Enter more data : (Y/N)");
                String choice = scanner.next();
                if (choice.toUpperCase().equals("N")) {
                    break;
                }
            }
                int[] arr=preparedStatement.executeBatch();
                for (int i = 0; i < arr.length; i++) {
                    if (arr[i]==0){
                        System.out.println("Query"+(i+1)+" not executed");
                    }
                }

        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }


    }
}