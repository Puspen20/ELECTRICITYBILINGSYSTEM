


// import java.sql.*;

// public class Conn {

//     Connection c;
//     Statement s;
//     Conn() {
//         try {
//             c = DriverManager.getConnection("jdbc:mysql:///ebs", "root", "sagar@1506");
//         // c = DriverManager.getConnection("jdbc:mysql:///ebs", "root", "sagar@1506");
//             s = c.createStatement();
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }
// }









import java.sql.*;

public class Conn {

    Connection c;
    Statement s;
    Conn() {
        try {
            c = DriverManager.getConnection("jdbc:mysql:///ebs", "root", "sagar@1506");
            s = c.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}