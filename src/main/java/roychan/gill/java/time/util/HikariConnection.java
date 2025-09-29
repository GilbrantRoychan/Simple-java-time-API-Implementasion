package roychan.gill.java.time.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.util.concurrent.ScheduledExecutorService;

public class HikariConnection {

    private static HikariDataSource hikariDataSource;


    // final field
    private static long IDLE_TIMEOUT = 6000L;

    static {
        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setJdbcUrl(System.getenv("jbc_url"));
        hikariConfig.setUsername("test");
        hikariConfig.setPassword("test");


        // set Connection Pool
        hikariConfig.setMinimumIdle(5);
        hikariConfig.setMaximumPoolSize(10);
        hikariConfig.setIdleTimeout(IDLE_TIMEOUT);
        hikariConfig.setMaxLifetime(IDLE_TIMEOUT * 10);

        hikariDataSource = new HikariDataSource(hikariConfig);
    }

    public  static HikariDataSource  hikariConnect(){
            return  hikariDataSource;
    }
}
