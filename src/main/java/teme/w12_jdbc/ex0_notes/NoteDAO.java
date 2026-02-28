package teme.w12_jdbc.ex0_notes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class NoteDAO {

    public static void createTableIfMissing() throws SQLException {
        try (Connection conn = getConnection();
             Statement st = conn.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS NOTES (\n" +
                    "    DESCRIPTION VARCHAR(200) NOT NULL UNIQUE,\n" +
                    "    PRIORITY TEXT CHECK( PRIORITY IN ('LOW', 'MEDIUM', 'HIGH')) NOT NULL,\n" +
                    "    STATE TEXT CHECK( STATE IN ('ACTIVE', 'COMPLETE')) NOT NULL,\n" +
                    "    DUE_DATE DATE\n" +
                    ")");
        }
    }

    public static List<NoteDTO> getAllNotes() {
        List<NoteDTO> notesList = new ArrayList<>();
        return notesList;
    }

    public static void insert(NoteDTO noteDTO) {
        //TODO
    }

    public static void update(NoteDTO noteDTO) {
        //TODO
    }

    public static void delete(String description) {
        //...
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:test.db");
    }
}
