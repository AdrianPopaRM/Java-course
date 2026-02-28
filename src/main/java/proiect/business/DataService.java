package proiect.business;

import proiect.data.dao.*;
import proiect.data.dto.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Date;

import static proiect.data.dao.AddressDAO.CREATE_ADDRESS_TABLE;
import static proiect.data.dao.ClientDAO.CREATE_CLIENT_TABLE;
import static proiect.data.dao.ReservationDAO.CREATE_RESERVATION_TABLE;
import static proiect.data.dao.RoomDAO.CREATE_ROOM_TABLE;
import static proiect.data.dao.SuiteDAO.CREATE_SUITE_TABLE;


public class DataService {

    public static void populateInitialData() throws SQLException {
        createTables();
        insertHotelRooms();
        insertDefaultData();

    }

    private static void insertHotelRooms() throws SQLException {
        insertSuiteData();
        insertRoomData();
    }

    private static void createTables() throws SQLException {
        try (Connection conn = UtilDAO.getConnection(); Statement st = conn.createStatement()) {
            st.execute(CREATE_SUITE_TABLE);
            st.execute(CREATE_ROOM_TABLE);
            st.execute(CREATE_ADDRESS_TABLE);
            st.execute(CREATE_CLIENT_TABLE);
            st.execute(CREATE_RESERVATION_TABLE);
        }
    }

    private static void insertDefaultData() throws SQLException {
        insertDefaultAddressData();
        insertDefaultClientData();
        insertDefaultReservationData();
    }

    private static void insertDefaultReservationData() throws SQLException {
        if(ReservationDAO.findAll().isEmpty()) {
            ReservationDAO.save(
                    new ReservationDTO(1, 305,
                            Date.valueOf("2020-10-15"), new Date(2020, 10, 27), null)
            );
//            ReservationDAO.save(
//                    new ReservationDTO(2, 204,
//                            new Date(2020, 10, 20), new Date(2020, 10, 22), "liniste")
//            );
//            ReservationDAO.save(
//                    new ReservationDTO(3, 403,
//                            new Date(2020, 10, 27), new Date(2020, 10, 30), "doar mic dejun")
//            );
        }
    }

    private static void insertDefaultAddressData() throws SQLException {
        if (AddressDAO.findAll().isEmpty()) {
            AddressDAO.save(
                    new AddressDTO("Alee Copou nr. 1-T", "700460", "Iasi", "Romania")
            );
            AddressDAO.save(
                    new AddressDTO("Bld. Tudor Vladimirescu nr. 23", "700230", "Iasi", "Romania")
            );
            AddressDAO.save(
                    new AddressDTO("Podu Ros nr. 45", "700310", "Iasi", "Romania")
            );
        }
    }

    private static void insertDefaultClientData() throws SQLException {
        if(ClientDAO.findAll().isEmpty()) {
            ClientDAO.save(
                    new ClientDTO("Alin", "Amarioarei", "alin@gmail.com", 1)
            );
            ClientDAO.save(
                    new ClientDTO("George", "Balan", "george@gmail.com", 2)
            );
            ClientDAO.save(
                    new ClientDTO("Sorin", "Scutaru", "sorin@gmail.com", 3)
            );
        }
    }

    private static void insertSuiteData() throws SQLException {
        if (SuiteDAO.findAll().isEmpty()) {
            SuiteDAO.save(new SuiteDTO(SuiteType.SINGLE, 1, 70));
            SuiteDAO.save(new SuiteDTO(SuiteType.DOUBLE, 2, 100));
            SuiteDAO.save(new SuiteDTO(SuiteType.TRIPLE, 3, 130));
            SuiteDAO.save(new SuiteDTO(SuiteType.PENTHOUSE, 4, 150));
        }
    }

    private static void insertRoomData() throws SQLException {
        if(RoomDAO.findAll().isEmpty()) {
            RoomDAO.save(new RoomDTO(101, new SuiteDTO(1), "Room 101"));
            RoomDAO.save(new RoomDTO(102, new SuiteDTO(1), "Room 102"));
            RoomDAO.save(new RoomDTO(103, new SuiteDTO(1), "Room 103"));
            RoomDAO.save(new RoomDTO(104, new SuiteDTO(1), "Room 104"));
            RoomDAO.save(new RoomDTO(201, new SuiteDTO(2), "Room 201"));
            RoomDAO.save(new RoomDTO(202, new SuiteDTO(2), "Room 202"));
            RoomDAO.save(new RoomDTO(203, new SuiteDTO(2), "Room 203"));
            RoomDAO.save(new RoomDTO(204, new SuiteDTO(2), "Room 204"));
            RoomDAO.save(new RoomDTO(205, new SuiteDTO(2), "Room 205"));
            RoomDAO.save(new RoomDTO(206, new SuiteDTO(2), "Room 206"));
            RoomDAO.save(new RoomDTO(207, new SuiteDTO(2), "Room 207"));
            RoomDAO.save(new RoomDTO(208, new SuiteDTO(2), "Room 208"));
            RoomDAO.save(new RoomDTO(209, new SuiteDTO(2), "Room 209"));
            RoomDAO.save(new RoomDTO(210, new SuiteDTO(2), "Room 210"));
            RoomDAO.save(new RoomDTO(301, new SuiteDTO(3), "Room 301"));
            RoomDAO.save(new RoomDTO(302, new SuiteDTO(3), "Room 302"));
            RoomDAO.save(new RoomDTO(303, new SuiteDTO(3), "Room 303"));
            RoomDAO.save(new RoomDTO(304, new SuiteDTO(3), "Room 304"));
            RoomDAO.save(new RoomDTO(305, new SuiteDTO(3), "Room 305"));
            RoomDAO.save(new RoomDTO(306, new SuiteDTO(3), "Room 306"));
            RoomDAO.save(new RoomDTO(307, new SuiteDTO(3), "Room 307"));
            RoomDAO.save(new RoomDTO(308, new SuiteDTO(3), "Room 308"));
            RoomDAO.save(new RoomDTO(401, new SuiteDTO(4), "Room 401"));
            RoomDAO.save(new RoomDTO(402, new SuiteDTO(4), "Room 402"));
            RoomDAO.save(new RoomDTO(403, new SuiteDTO(4), "Room 403"));
            RoomDAO.save(new RoomDTO(404, new SuiteDTO(4), "Room 404"));
        }
    }
}
