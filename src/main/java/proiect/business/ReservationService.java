package proiect.business;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static proiect.data.dao.AddressDAO.ADDRESS_TABLE;
import static proiect.data.dao.ClientDAO.*;
import static proiect.data.dao.ReservationDAO.*;
import static proiect.data.dao.RoomDAO.ROOM_TABLE;
import static proiect.data.dao.RoomDAO.SUITE_ID_COLUMN;
import static proiect.data.dao.SuiteDAO.SUITE_TABLE;
import static proiect.data.dao.UtilDAO.ID_COLUMN;
import static proiect.data.dao.UtilDAO.getConnection;

public class ReservationService {

    /*public static int getTotalPrice() {
        ReservationDTO reservationDTO = ReservationDAO.getReservationByClient(clietName);

        List<RoomDTO> rooms = reservationDTO.getRooms();

        Integer totalPrice = rooms.stream()
                .map(r -> r.getSuiteDTO().getPrice())
                .reduce(0, Integer::sum);

        return totalPrice;
    }*/

    public static void getAvailableReservationsByDate(Date startDate, Date endDate) throws SQLException {
        List<String> availableReservations = new ArrayList<>();
        String reservationData = "SELECT *" +
                " FROM " + RESERVATION_TABLE + " AS RES " +
                " JOIN " + CLIENT_TABLE + " AS CT ON RES." + CLIENT_ID_COLUMN + "=CT." + ID_COLUMN +
                " JOIN " + ADDRESS_TABLE + " AS AT ON CT." + ADDRESS_ID_COLUMN + "=AT." + ID_COLUMN +
                " JOIN " + ROOM_TABLE + " AS RT ON RES." + ROOM_ID_COLUMN + "=RT." + ID_COLUMN +
                " JOIN " + SUITE_TABLE + " AS ST ON RT." + SUITE_ID_COLUMN + "=ST." + ID_COLUMN +
                " WHERE " + START_DATE_COLUMN + " <= '" + startDate + "' AND " +
                END_DATE_COLUMN + " >= '" + endDate + "';";

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(reservationData)) {

            while (rs.next()) {
                availableReservations.add(rs.getString("RoomId"));
                availableReservations.add(rs.getString("Description"));
                availableReservations.add(rs.getString("Type"));
                availableReservations.add(rs.getString("PricePerNight"));
            }
        }
        System.out.println(availableReservations);
    }

    public static void getReservationByClient(String customerFirstName, String customerLastName) throws SQLException {
        List<String> clientReservation = new ArrayList<>();
        List<Date> clientDateReservation = new ArrayList<>();

        String reservationData = "SELECT * FROM " + RESERVATION_TABLE + " AS RES " +
                " JOIN " + CLIENT_TABLE + " AS CT ON RES." + CLIENT_ID_COLUMN + "=CT." + ID_COLUMN +
                " JOIN " + ADDRESS_TABLE + " AS AT ON CT." + ADDRESS_ID_COLUMN + "=AT." + ID_COLUMN +
                " JOIN " + ROOM_TABLE + " AS RT ON RES." + ROOM_ID_COLUMN + "=RT." + ID_COLUMN +
                " JOIN " + SUITE_TABLE + " AS ST ON RT." + SUITE_ID_COLUMN + "=ST." + ID_COLUMN +
                " WHERE " + FIRST_NAME_COLUMN + "='" + customerFirstName + "' AND " +
                LAST_NAME_COLUMN + "='" + customerLastName + "';";

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(reservationData)) {

            while (rs.next()) {
                clientReservation.add(rs.getString("FirstName"));
                clientReservation.add(rs.getString("LastName"));
                clientReservation.add(rs.getString("Email"));
                clientReservation.add(rs.getString("City"));
                clientReservation.add(rs.getString("Country"));
                clientReservation.add(rs.getString("Type"));
                clientReservation.add(rs.getString("Description"));
                clientReservation.add(rs.getString("PricePerNight"));
                clientReservation.add(rs.getString("ExtraInfo"));

                clientDateReservation.add(rs.getDate("StartDate"));
                clientDateReservation.add(rs.getDate("EndDate"));

            }
        }
        System.out.println("Client info: " + clientReservation);
        System.out.println("Interval date: " + clientDateReservation);
    }

    public static void getCustomerWithAddress(String customerFirstName, String customerLastName) throws SQLException {
        List<String> informationClient = new ArrayList<>();
        String clientData = "SELECT * FROM " + CLIENT_TABLE +
                " JOIN " + ADDRESS_TABLE + " ON " +
                CLIENT_TABLE + '.' + ADDRESS_ID_COLUMN + '=' +
                ADDRESS_TABLE + '.' + ID_COLUMN +
                " WHERE " + FIRST_NAME_COLUMN + "='" + customerFirstName + "' AND " +
                LAST_NAME_COLUMN + "='" + customerLastName + "';";

        try (Connection conn = getConnection();
             Statement ps = conn.createStatement();
             ResultSet rs = ps.executeQuery(clientData)) {

//            ps.setString(1, customerFirstName);
//            ps.setString(2, customerLastName);
//            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                informationClient.add(rs.getString("FirstName"));
                informationClient.add(rs.getString("LastName"));
                informationClient.add(rs.getString("Email"));
                informationClient.add(rs.getString("StreetNumber"));
                informationClient.add(rs.getString("ZipCode"));
                informationClient.add(rs.getString("City"));
                informationClient.add(rs.getString("Country"));
            }
//            rs.close();
        }
        System.out.println(informationClient);
    }
}
