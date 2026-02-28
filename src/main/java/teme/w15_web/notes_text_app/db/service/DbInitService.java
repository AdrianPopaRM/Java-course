package teme.w15_web.notes_text_app.db.service;

import teme.w15_web.notes_text_app.db.DbManager;
import teme.w15_web.notes_text_app.db.dto.Priority;
import teme.w15_web.notes_text_app.db.dto.State;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Initializes the DB as needed - creates missing tables, etc..
 * Should be called once, on app startup.
 */
public class DbInitService {

    public static void createMissingTables() {

        String sql = "CREATE TABLE IF NOT EXISTS NOTES ( " +

                "ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "DESCRIPTION TEXT NOT NULL, " +
                "DUE_DATE DATETIME," +

                //field + constraint to limit its values only to values of Priority enum
                "PRIORITY TEXT CHECK( PRIORITY IN ('" + Priority.LOW + "', '" + Priority.MEDIUM + "', '" + Priority.HIGH + "')) NOT NULL," +

                //field + constraint to limit its values only to values of State enum
                "STATE TEXT CHECK (STATE IN ('" + State.ACTIVE + "', '" + State.COMPLETED + "')) NOT NULL," +

                //extra constraint, to avoid duplicate notes
                " CONSTRAINT DESC_DATE_UQ UNIQUE (DESCRIPTION, DUE_DATE));";

        try (Connection conn = DbManager.getConnection();
             Statement st = conn.createStatement()) {

            st.execute(sql);

        } catch (SQLException e) {
            System.err.println("Error creating missing tables: " + e.getMessage());
        }
    }
}
