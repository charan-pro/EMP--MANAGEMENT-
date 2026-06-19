package database;
import java.sql.*;
import java.util.Scanner;


public class emp {

      private static final String url="jdbc:mysql://127.0.0.1:3306/harry";
        private static final String user="root";
         private static final String password="Sql@143";
         private static Scanner sc=new Scanner(System.in);

public static void  add_emp()
{
          System.out.println("insert the data:");
        String url = "jdbc:mysql://127.0.0.1:3306/harry";
        String user = "root";
        String password = "Sql@143";

        String query = "INSERT INTO emp1 (eid,ename, jobrole, hire_date,sal) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query);
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter emp id: ");
            int eid = sc.nextInt();
             sc.nextLine();
            System.out.println("Enter emp Name: ");
            String ename = sc.nextLine();
               
            System.out.println("Enter emp job role: ");
            String jobrole = sc.nextLine();
               
            System.out.println("Enter emp hire_date: ");
            java.sql.Date hire_date = java.sql.Date.valueOf(sc.next());
            
            System.out.println("Enter salaray : ");
            int sal = sc.nextInt();
                 


            pstmt.setInt(1, eid);
            pstmt.setString(2, ename);
            pstmt.setString(3, jobrole);
             pstmt.setDate(4, hire_date);
                 pstmt.setInt(5, sal);

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " record inserted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
}
 
public static void  display()
{

    
        String url = "jdbc:mysql://127.0.0.1:3306/harry";
        String user = "root";
        String password = "Sql@143";

        String query = "SELECT * FROM emp1";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("emp Table Data:");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("eid") + " | " +
                        rs.getString("ename") + " | " +
                        rs.getString("jobrole")+" | "+
                        rs.getString("hire_date")+"|"+
                        rs.getInt("sal")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }


}



public static void  update()
{
     String url = "jdbc:mysql://127.0.0.1:3306/harry";
        String user = "root";
        String password = "Sql@143";

        String query = "update emp1 set sal= ? FROM emp1 WHERE eid = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter eid to update: ");
            int eid = sc.nextInt();
              System.out.print("Enter sal to update: ");
            int sal = sc.nextInt();

              pstmt.setInt(1, eid);
               pstmt.setInt(1, sal);

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " record updated successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }


}

public static void delete()
{
      String url = "jdbc:mysql://127.0.0.1:3306/harry";
        String user = "root";
        String password = "Sql@143";

        String query = "DELETE FROM emp1 WHERE eid = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(query);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter eid to Delete: ");
            int eid = sc.nextInt();

            pstmt.setInt(1, eid);

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " record deleted successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }

public static void columnDetails()
{
    
}

    
    public static void main(String[] args)
    {
   
while (true) { 
    System.out.println("");
    System.out.println("1.---->TO ADD EMPLOYEE:");
     System.out.println("2.---->TO DISPLAY EMPLOYEE:");
     System.out.println("3.---->TO UPDATE EMPLOYEE:");
     System.out.println("4.---->TO DELETE EMPLOYEE:");
      System.out.println("5.---->EXIT:");
  Scanner sc=new Scanner(System.in);
  System.out.println("enter your choice:");
  int n=sc.nextInt();
      switch (n) {
          case 1:
            add_emp();
             break;
             case 2:
                display();
                    break;
                 case 3:
                   update();
                      break;
                     case 4:
                       delete();
                           break;
          default:
              throw new AssertionError();
      }
    
    
    
}

        }
}

    //     String url="jdbc:mysql://127.0.0.1:3306/harry";
    //     String user="root";
    //     String password="Sql@143";
        
    //   try(
    //   Connection conn=DriverManager.getConnection(url,user,password)){
    //   System.out.println("database connected succesfully");
    //   System.out.println("Emp management system");

    // //   Statement stmt=conn.createStatement();
    // //    int s=stmt.executeUpdate("create table emp1 (eid int,ename varchar(20),jobrole varchar(20),hire_date date,sal in);");
    // //    System.out.print("table created succesfully");
    // }
    // catch(SQLException e)
    // {
    //     e.printStackTrace();
    // }

   


        
