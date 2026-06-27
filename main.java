import java.sql.*;
import java.util.Scanner;
public class main {
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
        try {
        Connection con=DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/studentdb",
        "root",
        "*********"
    );
    Statement stmt=con.createStatement();
    int EXIT=1;
    System.out.println("Connection established successfully!");
    while(EXIT==1){
System.out.println("Enter the work to perform: Insert, Update, Delete, Display");

String choice=sc.nextLine();
if(choice.equalsIgnoreCase("Insert")){
    System.out.println("Enter the number of students:");
int n=sc.nextInt();
    for(int i=0;i<n;i++){
        System.out.println("Enter the details of student "+(i+1)+":");
        System.out.print("ID: ");
        int id=sc.nextInt();
        sc.nextLine(); // Consume the newline character
        System.out.print("Name: ");
        String name=sc.nextLine();
        System.out.print("Age: ");
        int age=sc.nextInt();
        sc.nextLine(); // Consume the newline character
         String sql="Insert into student values("+id+",'"+name+"',"+age+")";
         stmt.executeUpdate(sql);
    }
    }
else if(choice.equalsIgnoreCase("Update")){
    System.out.println("Enter the ID of the student to update:");
    int id=sc.nextInt();
    sc.nextLine(); // Consume the newline character
    System.out.print("Enter the new name: ");
    String name=sc.nextLine();
    System.out.print("Enter the new age: ");
    int age=sc.nextInt();
    sc.nextLine(); // Consume the newline character
    String sql="Update student set name='"+name+"', age="+age+" where id="+id;
    stmt.executeUpdate(sql);
}
else if(choice.equalsIgnoreCase("Delete")){
    System.out.println("Enter the ID of the student to delete:");
    int id=sc.nextInt();
    sc.nextLine(); // Consume the newline character
    String sql="Delete from student where id="+id;
    stmt.executeUpdate(sql);
}
else if(choice.equalsIgnoreCase("Display")){
    ResultSet rs=stmt.executeQuery("Select * from student");
    while(rs.next()){
        System.out.println("ID: "+rs.getInt(1)+" Name: "+rs.getString(2)+" Age: "+rs.getInt(3));
   
    }
}
    choice="";
    System.out.print("TO EXIT PRESS 0 ELSE PRESS 1: ");
    
EXIT=sc.nextInt();
sc.nextLine();
if(EXIT==0){
    System.out.println("Exiting the program...");
    System.exit(0);
}
}
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
}}
