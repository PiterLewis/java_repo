import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

Connection conn = null;
...

try {
    conn =
       DriverManager.getConnection("jdbc:mysql://192.168.1.85:port/db", "myjava","myjava1234");
 // Do something with the Connection

   ...
} catch (SQLException ex) {
    // handle any errors
    System.out.println("SQLException: " + ex.getMessage());
    System.out.println("SQLState: " + ex.getSQLState());
    System.out.println("VendorError: " + ex.getErrorCode());
}       
\end{lstlisting}
