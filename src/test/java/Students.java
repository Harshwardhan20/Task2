import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Students {
    public static void main(String[] args) {
        String query = "SELECT * FROM STUDENTS";
        try
            (Connection con = DBConnection.getDBConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query))
        {
            System.out.printf(
                    "%-15s %-8s %-10s %-8s%n",
                    "Name", "Std", "Division", "RollNo"
            );
            while (rs.next()){
                String studName = rs.getString(1);
                String std = rs.getString(2);
                String division = rs.getString(3);
                int rollno = rs.getInt(4);
                System.out.printf(
                        "%-15s %-8s %-10s %-8d%n",
                        studName, std, division, rollno
                );
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
