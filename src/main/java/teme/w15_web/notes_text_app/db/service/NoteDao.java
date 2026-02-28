package teme.w15_web.notes_text_app.db.service;

import teme.w15_web.notes_text_app.db.DbManager;
import teme.w15_web.notes_text_app.db.dto.NoteDto;
import teme.w15_web.notes_text_app.db.dto.Priority;
import teme.w15_web.notes_text_app.db.dto.State;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Simple DAO which take cares of loading/persisting objects of type NoteDTO to db.
 */
public class NoteDao {

    /**
     * Load list of notes from DB (all found)
     */
    public static List<NoteDto> getAll() {

        String sql = "SELECT *" +
                " FROM NOTES" +
                " ORDER BY DUE_DATE DESC, PRIORITY";

        List<NoteDto> notes = new ArrayList<>();

        try (Connection conn = DbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                notes.add(extractNoteFromResult(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error loading all notes: " + e.getMessage());
        }

        return notes;
    }

    /**
     * Load one specific note from DB (by id)
     */
    public static Optional<NoteDto> get(long id) {

        String sql = "SELECT * FROM NOTES WHERE ID=?";

        try (Connection conn = DbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    NoteDto note = extractNoteFromResult(rs);
                    return Optional.of(note);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error loading note with id " + id + " : " + e.getMessage());
        }
        return Optional.empty(); //default value
    }

    private static NoteDto extractNoteFromResult(ResultSet rs) throws SQLException {

        long id = rs.getLong("ID");
        String description = rs.getString("DESCRIPTION");
        Date dueDate = rs.getDate("DUE_DATE");

        //these ones need to be translated from String to their enum value
        Priority priority = Priority.valueOf(rs.getString("PRIORITY"));
        State state = State.valueOf(rs.getString("STATE"));

        return new NoteDto(id, description, dueDate, priority, state);
    }


    /**
     * Add a new note to DB
     */
    public static void insert(NoteDto note) {

        String sql = "INSERT INTO NOTES (DESCRIPTION, PRIORITY, DUE_DATE, STATE)" +
                " VALUES (?,?,?,?)";

        try (Connection conn = DbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, note.getDescription());
            ps.setString(2, note.getPriority().name());
            ps.setDate(3, note.getDueDate());
            ps.setString(4, note.getState().name());

            ps.execute();

        } catch (SQLException e) {
            System.err.println("Error inserting in db note " + note + " : " + e.getMessage());
        }
    }

    /**
     * Update an existing note in DB
     */
    public static void update(NoteDto note) {

        String sql = "UPDATE NOTES" +
                " SET DESCRIPTION=?, PRIORITY=?, DUE_DATE=?, STATE=? " +
                " WHERE ID=?";

        try (Connection conn = DbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            //set params for the prepared statement (based on dto data)
            ps.setString(1, note.getDescription());
            ps.setString(2, note.getPriority().name());
            ps.setDate(3, note.getDueDate());
            ps.setString(4, note.getState().name());
            ps.setLong(5, note.getId());

            //execute it (no results to read after this one)
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error while updating note " + note + " : " + e.getMessage());
        }
    }

    /**
     * Delete a note from DB (by id)
     */
    public static void delete(long id) {

        String sql = "DELETE FROM NOTES WHERE ID=?";

        try (Connection conn = DbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            //set params for the prepared statement
            ps.setLong(1, id);

            //execute it (no results to read after this one)
            ps.execute();

        } catch (SQLException e) {
            System.err.println("Error while deleting note " + id + ": " + e.getMessage());
        }
    }
}