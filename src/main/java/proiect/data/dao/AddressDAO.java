package proiect.data.dao;

import proiect.data.dto.AddressDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import static proiect.data.dao.UtilDAO.ID_COLUMN;
import static proiect.data.dao.UtilDAO.getConnection;

public class AddressDAO {

    public static final String ADDRESS_TABLE = "Address";
    public static final String STREET_NUMBER_COLUMN = "StreetNumber";
    public static final String ZIP_CODE_COLUMN = "ZipCode";
    public static final String CITY_COLUMN = "City";
    public static final String COUNTRY_COLUMN = "Country";

    public static final String CREATE_ADDRESS_TABLE = "CREATE TABLE IF NOT EXISTS " + ADDRESS_TABLE + " ( " +
            ID_COLUMN + " INTEGER NOT NULL PRIMARY KEY, " +
            STREET_NUMBER_COLUMN + " varchar(255) NOT NULL, " +
            ZIP_CODE_COLUMN + " varchar(255) NOT NULL, " +
            CITY_COLUMN + " varchar(255) NOT NULL, " +
            COUNTRY_COLUMN + " varchar(255) NOT NULL); ";

    public static void save(AddressDTO addressDTO) throws SQLException {
        String saveAddressStatement = "INSERT INTO " + ADDRESS_TABLE +
                "(" + STREET_NUMBER_COLUMN + ", " +
                ZIP_CODE_COLUMN + ", " +
                CITY_COLUMN + ", " +
                COUNTRY_COLUMN + ")" +
                " VALUES(?,?,?,?);";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(saveAddressStatement)) {

            ps.setString(1, addressDTO.getStreetNumber());
            ps.setString(2, addressDTO.getZipCode());
            ps.setString(3, addressDTO.getCity());
            ps.setString(4, addressDTO.getCountry());
            ps.execute();
        }
    }

    public static List<AddressDTO> findAll() throws SQLException {
        //                                        method reference to mapAddressDTO, from AddressDAO
        //                                        so that it can be apply in UtilDAO
        return UtilDAO.findAll(ADDRESS_TABLE, AddressDAO::mapAddressDTO);
    }

    private static AddressDTO mapAddressDTO(ResultSet rs) {
        try {
            return new AddressDTO(
                    rs.getInt(ID_COLUMN),
                    rs.getString(STREET_NUMBER_COLUMN),
                    rs.getString(ZIP_CODE_COLUMN),
                    rs.getString(CITY_COLUMN),
                    rs.getString(COUNTRY_COLUMN)
            );
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
