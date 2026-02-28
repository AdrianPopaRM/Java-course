package teme.w15_web.notes_text_app.db.dto;

import java.sql.Date;
import java.util.Objects;

public class NoteDto {

    private final long id;
    private final String description;
    private final Date dueDate;
    private final Priority priority;
    private final State state;

    public NoteDto(long id, String description, Date dueDate, Priority priority, State state) {
        this.id = id;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.state = state;
    }

    //version without id, needed for the case of new notes to insert in db (when id is not yet set/known)
    public NoteDto(String description, Date dueDate, Priority priority, State state) {
        this(-1, description, dueDate, priority, state);
    }

    public long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public Priority getPriority() {
        return priority;
    }

    public State getState() {
        return state;
    }

    @Override
    public String toString() {
        return "Note{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", dueDate=" + dueDate +
                ", priority=" + priority +
                ", state=" + state +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NoteDto note = (NoteDto) o;
        return id == note.id &&
                Objects.equals(description, note.description) &&
                Objects.equals(dueDate, note.dueDate) &&
                priority == note.priority &&
                state == note.state;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, description, dueDate, priority, state);
    }
}

