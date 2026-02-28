package proiect.data.dto;

import java.sql.Date;

public class ReservationDTO {
    private int id;
    private int clientId;
    private int roomId;
    private Date startDate;
    private Date endDate;
    private String extraInfo;

    public ReservationDTO(int clientId, int roomId, Date startDate, Date endDate, String extraInfo) {
        this.clientId = clientId;
        this.roomId = roomId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.extraInfo = extraInfo;
    }

//    public ReservationDTO(int id, int clientId, int roomId, Date startDate, Date endDate, String extraInfo) {
//        this(clientId, roomId, startDate, endDate, extraInfo);
//        this.id = id;
//    }

    public int getId() {
        return id;
    }

    public int getClientId() {
        return clientId;
    }

    public int getRoomId() {
        return roomId;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public String getExtraInfo() {
        return extraInfo;
    }
}
