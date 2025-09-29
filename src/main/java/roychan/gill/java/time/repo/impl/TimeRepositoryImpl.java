package roychan.gill.java.time.repo.impl;

import roychan.gill.java.time.entity.TimeEntity;
import roychan.gill.java.time.repo.TimeRepository;
import roychan.gill.java.time.util.HikariConnection;

import javax.management.relation.RelationSupport;
import java.sql.*;
import java.time.LocalDateTime;

public class TimeRepositoryImpl  implements TimeRepository {
    @Override
    public void create() {

//        menggunakan batch

        // logikanya adlalah
        /*
        * 1. ketika method create di buat, maka ID agan generate secara otomatis, create_at akan memasukan waktu sekarang dan experied akan  mengimput ex 1 menit kedepan
        * 2. dengan batch tambahkan query update dari Flase ke TRue
        * */


        try(Connection connection = HikariConnection.hikariConnect().getConnection()) {
            final String QUERY_SQL_CREATE = "INSERT INTO simple_java_time(created_at,expired_at) VALUES(?,?)";
            final String QUERY_SQL_UPDATE = "UPDATE simple_java_time SET is_expired=True WHERE Expired_at < NOW() AND is_expired = False;";

            try(PreparedStatement statement = connection.prepareStatement(QUERY_SQL_CREATE, Statement.RETURN_GENERATED_KEYS)) {
                statement.setObject(1, LocalDateTime.now());
                statement.setObject(2,LocalDateTime.now().plusMinutes(1)); // expired nya hanya 1 menit
//                TODO: uji coba dalam 1 menit ketika sudah selesai ubah menjadi 1 jam

                // execute statement
                statement.executeUpdate();
                ResultSet getID = statement.getGeneratedKeys();
                if (getID.next()){
                    System.out.println("Success Generated ID: " + getID.getInt(1));

                    try(Statement statement1 = connection.createStatement()) {
                        statement.executeUpdate(QUERY_SQL_UPDATE);
                    }
                }



            }


        }catch (SQLException e){
            throw new RuntimeException(e);
        }


    }
}
