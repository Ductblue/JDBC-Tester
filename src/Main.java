import java.sql.*;
public class Main{
    public static void main(String[] args)throws ClassNotFoundException {

        String url="jdbc:mysql://localhost:3306/student";
        String username="root";
        String password="Shreyansh@1975";
        String query="update employees set job_title='Java dev', salary=70000.0 where id=3;";
//        String query="delete from employees where id=4;";
//        String query="INSERT INTO employees(id, name, job_title, salary) VALUES (4, 'Rajiv', 'Half stack', 76000.0)";
//        String query="Select * from employees;";

        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("loaded successfully");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try{
            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("Connection was build");
            Statement stmt= con.createStatement();
            int rowsaffected=stmt.executeUpdate(query);

            if(rowsaffected>0)
            {
                System.out.println("updation successfully "+rowsaffected+" row(s) affected");
            }
            else {
                System.out.println("updation failed!!!");
            }

            // used to fetch the data from the sql
//            ResultSet rs= stmt.executeQuery(query);
//            while(rs.next()){
//                int id=rs.getInt("id");
//                String name=rs.getString("name");
//                String job_title=rs.getString("job_title");
//                double salary=rs.getDouble("salary");
//                System.out.println();
//                System.out.println("======================");
//                System.out.println("ID: "+id);
//                System.out.println("Name: "+name);
//                System.out.println("Job Title: "+job_title);
//                System.out.println("Salary: "+salary);
//            }
//            rs.close();

            stmt.close();
            con.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}