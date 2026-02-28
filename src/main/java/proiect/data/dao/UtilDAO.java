package proiect.data.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public final class UtilDAO {
    public static final String ID_COLUMN = "ID";

    private UtilDAO() {
    }

    //protected doar pt a fi accesat din clasele DAO care il extind
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:HotelReservation.db");
    }

    public static <T> List<T> findAll(String tableName, Function<ResultSet, T> dtoMapFunction) throws SQLException {
        String findAll = "SELECT * FROM " + tableName + ';';
        List<T> dtoList = new ArrayList<>();

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(findAll)) {

            while (rs.next()) {
                dtoList.add(dtoMapFunction.apply(rs));
            }
        }

        return dtoList;
    }
}
