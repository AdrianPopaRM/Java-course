package proiect.data.dto;

public class RoomDTO {
    private int id;
    private SuiteDTO suiteDTO;
    private String description;

    public RoomDTO(int id, SuiteDTO suiteDTO, String description) {
        this(suiteDTO, description);
        this.id = id;
    }

    public RoomDTO(SuiteDTO suiteDTO, String description) {
        this.suiteDTO = suiteDTO;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public SuiteDTO getSuiteDTO() {
        return suiteDTO;
    }

    public String getDescription() {
        return description;
    }
}
