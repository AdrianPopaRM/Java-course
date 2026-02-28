package proiect.data.dao;

import proiect.data.dto.SuiteDTO;
import proiect.data.dto.SuiteType;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import static proiect.data.dao.UtilDAO.ID_COLUMN;
import static proiect.data.dao.UtilDAO.getConnection;

public class SuiteDAO {
    public static final String SUITE_TABLE = "Suite";
    public static final String TYPE_COLUMN = "Type";
    public static final String SIZE_COLUMN = "Size";
    public static final String PRICE_PER_NIGHT_COLUMN = "PricePerNight";

    public static final String CREATE_SUITE_TABLE = "CREATE TABLE IF NOT EXISTS " + SUITE_TABLE + '(' +
            ID_COLUMN + " INTEGER NOT NULL PRIMARY KEY, " +
            TYPE_COLUMN + " VARCHAR(255) CHECK(" + TYPE_COLUMN + " IN ('" +
            SuiteType.SINGLE + "', '" + SuiteType.DOUBLE + "', '" +
            SuiteType.TRIPLE + "', '" + SuiteType.PENTHOUSE + "')) NOT NULL, " +
            SIZE_COLUMN + " INTEGER NOT NULL, " +
            PRICE_PER_NIGHT_COLUMN + " INTEGER NOT NULL);";

    public static void save(SuiteDTO suiteDTO) throws SQLException {
        String saveSuiteStatement = "INSERT INTO " + SUITE_TABLE +
                "(" + TYPE_COLUMN + ", " +
                SIZE_COLUMN + ", " +
                PRICE_PER_NIGHT_COLUMN + ")" +
                " VALUES(?,?,?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(saveSuiteStatement)) {

            ps.setString(1, suiteDTO.getType().toString());
            ps.setInt(2, suiteDTO.getSize());
            ps.setInt(3, suiteDTO.getPrice());
            ps.execute();
        }
    }

    public static List<SuiteDTO> findAll() throws SQLException {
        return UtilDAO.findAll(SUITE_TABLE, SuiteDAO::mapSuiteDTO);
    }

    public static SuiteDTO mapSuiteDTO(ResultSet rs) {
        try {
            int id = rs.getInt(ID_COLUMN);
            SuiteType type = SuiteType.valueOf(rs.getString(TYPE_COLUMN));
            int size = rs.getInt(SIZE_COLUMN);
            int price = rs.getInt(PRICE_PER_NIGHT_COLUMN);

            return new SuiteDTO(id, type, size, price);

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
