package DAO;

public interface HotelReservationInterface {

    void viewAvailableRooms();

    void reserveRoom(String guestName, int roomNumber, long contactNumber);

    void viewReservations();

    void getRoomNumber(String guestName, long contactNumber);

    void updateReservation(int reservationId, int option, String guestName, long contactNumber);

    void cancelReservation(int reservationId);

    void checkoutReservation(int reservationId);
}