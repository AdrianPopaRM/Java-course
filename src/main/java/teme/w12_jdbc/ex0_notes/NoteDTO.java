package teme.w12_jdbc.ex0_notes;

import java.sql.Date;
import java.util.Objects;

public class NoteDTO {

    private String description;
    private Priority priority;
    private State state;
    private Date dueDate;

    public NoteDTO(String description, Priority priority, State state, Date dueDate) {
        this.description = description;
        this.priority = priority;
        this.state = state;
        this.dueDate = dueDate;
    }

    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }

    public State getState() {
        return state;
    }

    public Date getDueDate() {
        return dueDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NoteDTO noteDTO = (NoteDTO) o;

        return Objects.equals(description, noteDTO.description) &&
                priority == noteDTO.priority &&
                state == noteDTO.state &&
                Objects.equals(dueDate, noteDTO.dueDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, priority, state, dueDate);
    }

    @Override
    public String toString() {
        return "NoteDTO{" +
                "description='" + description + '\'' +
                ", priority=" + priority +
                ", state=" + state +
                ", dueDate=" + dueDate +
                '}';
    }
}

enum Priority {LOW, MEDIUM, HIGH}

enum State {ACTIVE, COMPLETED}
