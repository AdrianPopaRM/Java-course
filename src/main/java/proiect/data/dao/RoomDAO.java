package proiect.data.dao;

import proiect.data.dto.RoomDTO;
import proiect.data.dto.SuiteDTO;
import proiect.data.dto.SuiteType;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static proiect.data.dao.SuiteDAO.*;
import static proiect.data.dao.UtilDAO.ID_COLUMN;
import static proiect.data.dao.UtilDAO.getConnection;

public class RoomDAO {
    public static final String ROOM_TABLE = "Room";
    public static final String SUITE_ID_COLUMN = "SuiteID";
    public static final String DESCRIPTION_COLUMN = "Description";

    public static final String CREATE_ROOM_TABLE = "CREATE TABLE IF NOT EXISTS " + ROOM_TABLE + '(' +
            ID_COLUMN + " INTEGER NOT NULL PRIMARY KEY, " +
            SUITE_ID_COLUMN + " INTEGER REFERENCES " + SUITE_TABLE + '(' + ID_COLUMN + "), " +
            DESCRIPTION_COLUMN + " VARCHAR(255));";


    public static void save(RoomDTO roomDTO) throws SQLException {
        String saveRoomStatement = "INSERT INTO " + ROOM_TABLE +
                "(" + ID_COLUMN + ", " +
                SUITE_ID_COLUMN + ", " +
                DESCRIPTION_COLUMN + ')' +
                " VALUES(?,?,?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(saveRoomStatement)) {

            ps.setInt(1, roomDTO.getId());
            ps.setInt(2, roomDTO.getSuiteDTO().getId());
            ps.setString(3, roomDTO.getDescription());
            ps.execute();
        }
    }

    public static List<RoomDTO> findAll() throws SQLException {
        String findAll = "SELECT *, Suite.ID as " + SUITE_ID_COLUMN +
                " FROM " + ROOM_TABLE +
                " JOIN " + SUITE_TABLE + " ON " +
                ROOM_TABLE + '.' + SUITE_ID_COLUMN + '=' +
                SUITE_TABLE + '.' + ID_COLUMN + ';';
        List<RoomDTO> dtoList = new ArrayList<>();

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(findAll)) {

            while (rs.next()) {
                dtoList.add(mapRoomDTO(rs));
            }
        }

        return dtoList;
    }

    private static RoomDTO mapRoomDTO(ResultSet rs) {
        try {
            return new RoomDTO(
                    rs.getInt(ID_COLUMN),
                    new SuiteDTO(
                            rs.getInt(SUITE_ID_COLUMN),
                            SuiteType.valueOf(rs.getString(TYPE_COLUMN)),
                            rs.getInt(SIZE_COLUMN),
                            rs.getInt(PRICE_PER_NIGHT_COLUMN)
                    ),
                    rs.getString(DESCRIPTION_COLUMN)
            );
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
