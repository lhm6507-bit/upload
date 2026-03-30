package com.hm.pra.main;

import java.sql.*;

public class DBManager {
    public static Connection connect() throws SQLException {
        String url = "jdbc:oracle:thin:@10.1.82.127:1521:XE";
        // 클라우드
        // String url2 = "jdbc:oracle:thin:@eg6skguj9kvbijiu_medium?TNS_ADMIN=C:/mzz/Wallet_EG6SKGUJ9KVBIJIU";

        return DriverManager.getConnection(url, "c##hm1004", "hm1004");
    }

    public static void close(Connection con, PreparedStatement ps,  ResultSet rs) {
        try {


            if (rs != null) {
                rs.close();
            }
            ps.close();
            con.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
