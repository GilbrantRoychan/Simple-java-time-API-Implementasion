package roychan.gill.java.time;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import roychan.gill.java.time.util.HikariConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionTest {

    @Test
    void testConnection() {
        try(Connection connection = HikariConnection.hikariConnect().getConnection();) {

            if (connection!=null){
                System.out.println("Success Conenct");
            }

        }catch (SQLException e){
            Assertions.fail(e);
        }
    }
}
