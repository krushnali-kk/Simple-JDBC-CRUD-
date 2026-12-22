import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class crud{
    static final String url="jdbc:mysql://localhost:3306/school";
    static final String user="root";
    static final String pass="root";

    public static void main(String cp[]){
        try{
            Connection con= DriverManager.getConnection(url,user,pass);
            System.out.println("Connection Established");

            /*String insert="insert into students(id,name,age) values(?,?,?)";
            PreparedStatement smt=con.prepareStatement(insert);
            smt.setInt(1,101);
            smt.setInt(1,102);
            smt.setString(2,"Rahul");
            smt.setString(2,"Priya");
            smt.setInt(3,20);
            smt.setInt(3,20);
            smt.executeUpdate();
            System.out.println("Record inserted");*/

            System.out.println("Reading records ");
            String select="select * from students";
            Statement selectsmt=con.createStatement();
            ResultSet rs=selectsmt.executeQuery(select);
            while (rs.next()){
                System.out.println("ID: "+rs.getInt("id")+" Name: "+rs.getString("name")+" Age: "+rs.getInt("age"));
            }

            String update="update students set age=? where id=?";
            PreparedStatement updatesmt=con.prepareStatement(update);
            updatesmt.setInt(1,21);
            updatesmt.setInt(2,101);
            updatesmt.executeUpdate();
            System.out.println("Record updated");

            String delete="delete from students where id=?";
            PreparedStatement deletesmt=con.prepareStatement(delete);
            deletesmt.setInt(1,101);
            deletesmt.executeUpdate();
            System.out.println("Record deleted");



            con.close();


        }
        catch(Exception e){
            System.out.println("Error"+e.getMessage());
        }
    }
}
