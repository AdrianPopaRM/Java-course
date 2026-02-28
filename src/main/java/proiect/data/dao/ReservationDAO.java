package proiect.data.dao;

import proiect.data.dto.ReservationDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import static proiect.data.dao.ClientDAO.CLIENT_TABLE;
import static proiect.data.dao.RoomDAO.ROOM_TABLE;
import static proiect.data.dao.UtilDAO.ID_COLUMN;
import static proiect.data.dao.UtilDAO.getConnection;

public class ReservationDAO {
    public static final String RESERVATION_TABLE = "Reservation";
    public static final String CLIENT_ID_COLUMN = "ClientId";
    public static final String ROOM_ID_COLUMN = "RoomId";
    public static final String START_DATE_COLUMN = "StartDate";
    public static final String END_DATE_COLUMN = "EndDate";
    public static final String EXTRA_INFO_COLUMN = "ExtraInfo";

    public static final String CREATE_RESERVATION_TABLE = "CREATE TABLE IF NOT EXISTS " + RESERVATION_TABLE + '(' +
            ID_COLUMN + " INTEGER NOT NULL PRIMARY KEY, " +
            CLIENT_ID_COLUMN + " VARCHAR(255) REFERENCES " +
                CLIENT_TABLE + '(' + ID_COLUMN + "), " +
            ROOM_ID_COLUMN + " VARCHAR(255) REFERENCES " +
                ROOM_TABLE + '(' + ID_COLUMN + "), " +
            START_DATE_COLUMN + " DATE NOT NULL, " +
            END_DATE_COLUMN + " DATE NOT NULL, " +
            EXTRA_INFO_COLUMN + " TEXT);";

    public static void save(ReservationDTO reservationDTO) throws SQLException {
        String saveReservationStatement = "INSERT INTO " + RESERVATION_TABLE +
                "(" + CLIENT_ID_COLUMN + ", " +
                ROOM_ID_COLUMN + ", " +
                START_DATE_COLUMN + ", " +
                END_DATE_COLUMN + ", " +
                EXTRA_INFO_COLUMN + ")" +
                " VALUES(?,?,?,?,?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(saveReservationStatement)) {

            ps.setInt(1, reservationDTO.getClientId());
            ps.setInt(2, reservationDTO.getRoomId());
            ps.setDate(3, reservationDTO.getStartDate());
            ps.setDate(4, reservationDTO.getEndDate());
            ps.setString(5, reservationDTO.getExtraInfo());
            ps.execute();
        }
    }
    public static List<ReservationDTO> findAll() throws SQLException {
        return UtilDAO.findAll(RESERVATION_TABLE, ReservationDAO::mapReservationDTO);
    }

    private static ReservationDTO mapReservationDTO(ResultSet rs) {
        try {
            return new ReservationDTO(
                    rs.getInt(CLIENT_ID_COLUMN),
                    rs.getInt(ROOM_ID_COLUMN),
                    rs.getDate(START_DATE_COLUMN),
                    rs.getDate(END_DATE_COLUMN),
                    rs.getString(EXTRA_INFO_COLUMN)
            );
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
