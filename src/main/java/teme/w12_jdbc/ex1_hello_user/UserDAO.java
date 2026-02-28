package teme.w12_jdbc.ex1_hello_user;

import java.sql.*;
import java.util.Optional;

public class UserDAO {
    public static void createUserTableIfMissing() throws SQLException {

        try (Connection conn = getConnection();
             Statement st = conn.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS USER (\n" +
                    "    NAME VARCHAR(200) NOT NULL UNIQUE,\n" +
                    "    LOGIN_TIME DATETIME\n" +
                    ")");
        }
    }

    public static Optional<UserDTO> getUser() throws SQLException {
        String selectUserSQL = "select * from USER;";

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(selectUserSQL)) {

            if (rs.next()) {
                return Optional.of(new UserDTO(rs.getString("NAME"), rs.getTimestamp("LOGIN_TIME").toLocalDateTime()));
            }
        }
        return Optional.empty();
    }

    public static void update(UserDTO userDTO) throws SQLException {
        String updateLoginTime = "UPDATE USER SET LOGIN_TIME = ? WHERE NAME = ?;";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(updateLoginTime)) {

            Timestamp timestamp = Timestamp.valueOf(userDTO.getLoginTime());

            ps.setTimestamp(1, timestamp);
            ps.setString(2, userDTO.getName());
            ps.execute();
        }
    }

    public static void save(UserDTO userDTO) throws SQLException {
        String saveNewUser = "INSERT INTO USER(NAME,LOGIN_TIME)" +
                "VALUES(?,?);";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(saveNewUser)) {

            Timestamp timestamp = Timestamp.valueOf(userDTO.getLoginTime());

            ps.setString(1, userDTO.getName());
            ps.setTimestamp(2, timestamp);
            ps.execute();
        }
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:HelloUser.db");
    }
}
