package teme.w15_web.notes_text_app.db.service;

import teme.w15_web.notes_text_app.db.dto.NoteDto;
import teme.w15_web.notes_text_app.db.dto.Priority;
import teme.w15_web.notes_text_app.db.dto.State;

import java.sql.Date;
import java.util.List;

/**
 * Example of some manual tests for NoteDAO.
 * <p>
 * Note: this can be used for easier manual testing,
 * but should normally be removed once we have full junit tests
 * (see the proper JUnit test: NoteDAOTest)
 */
public class NoteDao_TempManualTest {

    public static void main(String[] args) {

        List<NoteDto> notes = NoteDao.getAll();
        System.out.println("\nCurrent notes: " + notes.size());
        notes.forEach(System.out::println);

        System.out.println("\nInserting a new note...");
        //build a new note - I don't have an ID yet (to set)
        NoteDto newNote = new NoteDto(
                "drink",
                new Date(System.currentTimeMillis()),
                Priority.HIGH,
                State.ACTIVE);
        NoteDao.insert(newNote);

        notes = NoteDao.getAll();
        newNote = notes
                .stream()
                .filter(i -> i.getDescription().equalsIgnoreCase("drink"))
                .findFirst().orElse(null);
        System.out.println("Newest inserted note (from db, including id): " + newNote);

        System.out.println("\nUpdating description of newest note...");
        NoteDto updatedNote = new NoteDto(
                newNote.getId(),
                "drink and sleep", //UPDATED description!
                newNote.getDueDate(), newNote.getPriority(), newNote.getState());
        NoteDao.update(updatedNote);

        updatedNote = NoteDao.get(updatedNote.getId()).orElse(null);
        System.out.println("Updated note: " + updatedNote);
        notes = NoteDao.getAll();
        System.out.println("Current list size: " + notes.size());

        System.out.println("\nDeleting newest note...");
        NoteDao.delete(newNote.getId());
        notes = NoteDao.getAll();
        System.out.println("Current list size after delete: " + notes.size());
    }
}
