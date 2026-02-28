package teme.w15_web.notes_text_app;

import spark.Request;
import spark.Response;
import spark.Spark;
import teme.w15_web.notes_text_app.db.dto.NoteDto;
import teme.w15_web.notes_text_app.db.dto.Priority;
import teme.w15_web.notes_text_app.db.dto.State;
import teme.w15_web.notes_text_app.db.service.NoteDao;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.util.stream.Collectors.toList;

public class NotesAppWeb {
    public static void main(String[] args) {

        Spark.staticFileLocation("w15_web/public");

        Spark.get("/notes", (Request req, Response res) -> showNotesPage_v3(req, res));

        Spark.get("/add", (Request req, Response res) -> showAddNotePage(req, res));
        Spark.post("/add", (Request req, Response res) -> handleAddNoteRequest(req, res));

        Spark.get("/edit", (Request req, Response res) -> showEditNotePage(req, res));
        Spark.post("/edit", (Request req, Response res) -> handleEditNoteRequest(req, res));
    }

    private static String showEditNotePage(Request req, Response res) {
        //read param from url
        String idParam = req.queryParams("id");

        //get note from db, based on id
        long id = Long.parseLong(idParam);
        Optional<NoteDto> optNote = NoteDao.get(id);
        if (optNote.isEmpty()) {
            return "Error editing note with id " + id + ": not found in db!";
        }
        NoteDto note = optNote.get();

        //prepare model (with current fields)
        Map<String, Object> model = new HashMap<>();
        model.put("currentDescription", note.getDescription());
        model.put("currentDueDate", note.getDueDate());
        model.put("priority", note.getPriority());
        return SparkUtil.render(model, "w15_web/edit.vm");
    }

    private static String handleEditNoteRequest(Request req, Response res) {
        //TODO: update!!
        //read form data (including id)
        //update in db!
        return null;
    }

    private static String showAddNotePage(Request req, Response res) {
        Map<String, Object> model = new HashMap<>();
        return SparkUtil.render(model, "w15_web/add.vm");
    }

    private static String handleAddNoteRequest(Request req, Response res) {
        String description = req.queryParams("description");

        String dateParam = req.queryParams("dueDate");
        java.sql.Date date = dateParam.isEmpty() ? null : Date.valueOf(dateParam);

        Priority priority = Priority.valueOf(req.queryParams("priority"));
        State state = State.ACTIVE; //TODO!!!
        NoteDao.insert(new NoteDto(description, date, priority, state));

        return showNotesPage_v3(req, res);
    }

    private static String showNotesPage_v2(Request req, Response res) {
        //version1 - to simple, no formatting
            /*return NoteDao.getAll().stream()
                    .map(note -> note.toString())
                    .collect(Collectors.joining("<br>"));*/

        //version2: formatted as a HTML table
        String result = "<table>" +
                "<tr>" +
                "  <th>Id</th>" +
                "  <th>Description</th>" +
                "  <th>Due Date</th>" +
                "  <th>Priority</th>" +
                "  <th>State</th>" +
                "</tr>";

        List<NoteDto> notes = NoteDao.getAll();
        for (NoteDto n : notes) {
            result += "" +
                    "<tr>" +
                    "  <td>" + n.getId() + "</td>" +
                    "  <td>" + n.getDescription() + "</td>" +
                    "  <td>" + n.getDueDate() + "</td>" +
                    "  <td>" + n.getPriority() + "</td>" +
                    "  <td>" + n.getState() + "</td>" +
                    "</tr>";
        }

        result += "</table>";
        return result;
    }

    private static String showNotesPage_v3(Request req, Response res) {
        List<NoteDto> notesList = NoteDao.getAll();
        notesList = notesList.stream()
                .sorted((n1, n2) -> Long.compare(n1.getId(), n2.getId()))
                .collect(toList());
        Map<String, Object> model = new HashMap<>();
        model.put("notes", notesList);
        return SparkUtil.render(model, "w15_web/notes_list.vm");
    }
}
