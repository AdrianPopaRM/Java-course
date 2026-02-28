package proiect;

import proiect.business.DataService;
import proiect.business.ReservationService;

import java.sql.SQLException;
import java.util.Date;

public class HotelReservationApp {
    public static void main(String[] args) throws SQLException {
        DataService.populateInitialData();

        ReservationService.getCustomerWithAddress("George", "Balan");
        System.out.println();
        //ReservationService.getReservationByClient("Sorin", "Scutaru");
        System.out.println();
        ReservationService.getAvailableReservationsByDate(new Date(2020,10,24), new Date(2020,10,26));
    }
}
