package proiect.data.dao;

import proiect.data.dto.ClientDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import static proiect.data.dao.AddressDAO.ADDRESS_TABLE;
import static proiect.data.dao.UtilDAO.ID_COLUMN;
import static proiect.data.dao.UtilDAO.getConnection;

public class ClientDAO {
    public static final String CLIENT_TABLE = "Client";
    public static final String FIRST_NAME_COLUMN = "FirstName";
    public static final String LAST_NAME_COLUMN = "LastName";
    public static final String EMAIL_COLUMN = "Email";
    public static final String ADDRESS_ID_COLUMN = "AddressId";

    public static final String CREATE_CLIENT_TABLE = " CREATE TABLE IF NOT EXISTS " + CLIENT_TABLE + " ( " +
            ID_COLUMN + " INTEGER NOT NULL PRIMARY KEY, " +
            FIRST_NAME_COLUMN + " VARCHAR(255) NOT NULL, " +
            LAST_NAME_COLUMN + " VARCHAR(255) NOT NULL, " +
            EMAIL_COLUMN + " VARCHAR(255) NOT NULL UNIQUE, " +
            ADDRESS_ID_COLUMN + " INTEGER NOT NULL REFERENCES " + ADDRESS_TABLE + '(' + ID_COLUMN + ")); ";

    public static void save(ClientDTO clientDTO) throws SQLException {
        String saveClientStatement = "INSERT INTO " + CLIENT_TABLE +
                "(" + FIRST_NAME_COLUMN + ", " +
                LAST_NAME_COLUMN + ", " +
                EMAIL_COLUMN + ", " +
                ADDRESS_ID_COLUMN + ")" +
                " VALUES(?,?,?,?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(saveClientStatement)) {

            ps.setString(1, clientDTO.getFirstName());
            ps.setString(2, clientDTO.getLastName());
            ps.setString(3, clientDTO.getEmail());
            ps.setInt(4, clientDTO.getAddressId());
            ps.execute();
        }
    }

    public static List<ClientDTO> findAll() throws SQLException {
        return UtilDAO.findAll(CLIENT_TABLE, ClientDAO::mapClientDTO);
    }

    public static ClientDTO mapClientDTO(ResultSet rs) {
        try {
            return new ClientDTO(
                    rs.getInt(ID_COLUMN),
                    rs.getString(FIRST_NAME_COLUMN),
                    rs.getString(LAST_NAME_COLUMN),
                    rs.getString(EMAIL_COLUMN),
                    rs.getInt(ADDRESS_ID_COLUMN)
            );
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
