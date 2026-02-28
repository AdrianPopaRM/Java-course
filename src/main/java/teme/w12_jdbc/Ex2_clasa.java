//package teme.w12_jdbc;

//
//import java.sql.*;
//import java.time.LocalDateTime;
//
///*
//Structura tabela - coloane:
//- ID: integer, PK - or just use default ROWID (in sqlite)
//- TIME: datetime (or: text), not null
//- ELEPHANTS_COUNT: integer, not null
//
//Sql for create table:
//
//CREATE TABLE IF NOT EXISTS (
//    TIME text not null,
//    ELEPHANTS_COUNT integer not null
//)
//
//*/
//public class Ex2_clasa {
//
//    public static void main(String[] args) throws SQLException {
//
//        createTable();
//
//        int lastCount = loadLastCountFromTable();
//
//        if (lastCount < 7) {
//            System.out.println((lastCount + 1) + " elephants on a spider web");
//            insertNextRow(lastCount);
//        } else {
//            System.out.println((lastCount + 1) + " elephants, broke the web!");
//            deleteAllRows();
//        }
//
//        printAllRowsOfTable();
//    }
//
//    private static void deleteAllRows() throws SQLException {
//        String deleteRows = "delete from elephants";
//
//        try (Connection conn = getConnection();
//             Statement st = conn.createStatement()) {
//
//            st.execute(deleteRows);
//        }
//    }
//
//    private static void insertNextRow(int lastCount) throws SQLException {
//        //insert row
//        String insertRowSql = "INSERT INTO ELEPHANTS(TIME,ELEPHANTS_COUNT) VALUES(?,?)";
//
//        try (Connection conn = getConnection();
//             PreparedStatement ps = conn.prepareStatement(insertRowSql)) {
//
//            ps.setString(1, LocalDateTime.now().toString());
//            ps.setInt(2, lastCount + 1);
//            ps.execute();
//        }
//    }
//
//    private static int loadLastCountFromTable() throws SQLException {
//        String loadLastCountSql = "select ELEPHANTS_COUNT from elephants order by rowid desc limit 1";
//        try (Connection conn = getConnection();
//             Statement st = conn.createStatement();
//             ResultSet rs = st.executeQuery(loadLastCountSql)) {
//
//            int count = 0;
//            if (rs.next()) {
//                count = rs.getInt("ELEPHANTS_COUNT");
//            }
//            return count;
//        }
//    }
//
//    private static void printAllRowsOfTable() throws SQLException {
//        //read and print all rows from db:
//        String loadRowsSql = "select * from elephants";
//        try (Connection conn = getConnection();
//             Statement st = conn.createStatement();
//             ResultSet rs = st.executeQuery(loadRowsSql)) {
//
//            while (rs.next()) {
//                String time = rs.getString("TIME");
//                int count = rs.getInt("ELEPHANTS_COUNT");
//                System.out.println("Row: " + time + "," + count);
//            }
//        }
//    }
//
//    private static void createTable() throws SQLException {
//        //create table
//        String createTableSelect = "CREATE TABLE IF NOT EXISTS ELEPHANTS (" +
//                "    TIME text not null," +
//                "    ELEPHANTS_COUNT integer not null" +
//                ")";
//
//        try (Connection conn = getConnection();
//             Statement st = conn.createStatement()) {
//            st.execute(createTableSelect);
//        }
//    }
//
//    private static Connection getConnection() throws SQLException {
//        return DriverManager.getConnection("jdbc:sqlite:w11.db");
//    }
//}
//
