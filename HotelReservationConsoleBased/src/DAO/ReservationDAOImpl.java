package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import util.DBConnection;

public class ReservationDAOImpl implements HotelReservationInterface {

    Connection con;

    public ReservationDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public void viewAvailableRooms() {

        String sql = "SELECT room_number FROM rooms WHERE is_available = TRUE";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("Available Rooms:");
            while (rs.next()) {
                System.out.println("Room Number: " + rs.getInt("room_number"));
            }

        } catch (SQLException e) {
            System.err.println("Unable to fetch available rooms.");
            e.printStackTrace();
        }
    }

    @Override
    public void reserveRoom(String guest, int roomNo, long mobile) {

        try {

            con.setAutoCommit(false);

            String check = "SELECT is_available FROM rooms WHERE room_number=?";
            PreparedStatement checkPs = con.prepareStatement(check);
            checkPs.setInt(1, roomNo);

            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {
                System.out.println("Room does not exist.");
                con.rollback();
                con.setAutoCommit(true);
                return;
            }

            if (!rs.getBoolean("is_available")) {
                System.out.println("Room already reserved.");
                con.rollback();
                con.setAutoCommit(true);
                return;
            }

            String insert = "INSERT INTO reservations(guest_name,room_number,contact_number) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(insert);
            ps.setString(1, guest);
            ps.setInt(2, roomNo);
            ps.setLong(3, mobile);

            int n = ps.executeUpdate();

            if (n > 0) {

                String updateRoom = "UPDATE rooms SET is_available=false WHERE room_number=?";
                PreparedStatement updatePs = con.prepareStatement(updateRoom);

                updatePs.setInt(1, roomNo);
                updatePs.executeUpdate();

                con.commit();
                System.out.println("Reservation Successful.");

            } else {
                con.rollback();
                System.out.println("Reservation failed.");
            }

            con.setAutoCommit(true);

        } catch (SQLException e) {

            try {
                con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }

    @Override
    public void viewReservations() {

        String sql = "SELECT * FROM reservations";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("Reservations List:");
            System.out.println("ID | Guest | Room | Contact | Date | Status");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("reservation_id") + " | "
                                + rs.getString("guest_name") + " | "
                                + rs.getInt("room_number") + " | "
                                + rs.getLong("contact_number") + " | "
                                + rs.getString("reservation_date") + " | "
                                + rs.getString("status"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void getRoomNumber(String guest, long contact) {

        String sql = "SELECT room_number FROM reservations WHERE guest_name=? AND contact_number=? AND status='ACTIVE'";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, guest);
            ps.setLong(2, contact);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Your Room Number: " + rs.getInt("room_number"));

            } else {

                System.out.println("Reservation not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateReservation(int id, int option, String guest, long contact) {

        try {

            String check = "SELECT status FROM reservations WHERE reservation_id=?";
            PreparedStatement ps = con.prepareStatement(check);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Reservation not found.");
                return;
            }

            String status = rs.getString("status");

            if (status.equalsIgnoreCase("CANCELLED") || status.equalsIgnoreCase("CHECKED_OUT")) {
                System.out.println("Cannot update cancelled or completed reservation.");
                return;
            }

            String sql = "";

            if (option == 1) {
                sql = "UPDATE reservations SET guest_name=? WHERE reservation_id=?";
            } else if (option == 2) {
                sql = "UPDATE reservations SET contact_number=? WHERE reservation_id=?";
            } else {
                sql = "UPDATE reservations SET guest_name=?, contact_number=? WHERE reservation_id=?";
            }

            PreparedStatement update = con.prepareStatement(sql);

            if (option == 1) {

                update.setString(1, guest);
                update.setInt(2, id);

            } else if (option == 2) {

                update.setLong(1, contact);
                update.setInt(2, id);

            } else {

                update.setString(1, guest);
                update.setLong(2, contact);
                update.setInt(3, id);
            }

            int n = update.executeUpdate();

            if (n > 0)
                System.out.println("Reservation Updated Successfully.");
            else
                System.out.println("Update failed.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void cancelReservation(int id) {

        try {

            con.setAutoCommit(false);

            String check = "SELECT room_number FROM reservations WHERE reservation_id=? AND status='ACTIVE'";
            PreparedStatement ps = con.prepareStatement(check);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {

                System.out.println("Reservation not found.");
                con.rollback();
                con.setAutoCommit(true);
                return;
            }

            int roomNo = rs.getInt("room_number");

            String cancel = "UPDATE reservations SET status='CANCELLED' WHERE reservation_id=?";
            PreparedStatement cancelPs = con.prepareStatement(cancel);

            cancelPs.setInt(1, id);
            cancelPs.executeUpdate();

            String updateRoom = "UPDATE rooms SET is_available=true WHERE room_number=?";
            PreparedStatement roomPs = con.prepareStatement(updateRoom);

            roomPs.setInt(1, roomNo);
            roomPs.executeUpdate();

            con.commit();
            con.setAutoCommit(true);

            System.out.println("Reservation Cancelled Successfully.");

        } catch (SQLException e) {

            try {
                con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }

    @Override
    public void checkoutReservation(int id) {

        try {

            con.setAutoCommit(false);

            String check = "SELECT room_number FROM reservations WHERE reservation_id=? AND status='ACTIVE'";
            PreparedStatement ps = con.prepareStatement(check);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {

                System.out.println("Reservation not found.");
                con.rollback();
                con.setAutoCommit(true);
                return;
            }

            int roomNo = rs.getInt("room_number");

            String checkout = "UPDATE reservations SET status='CHECKED_OUT' WHERE reservation_id=?";
            PreparedStatement checkoutPs = con.prepareStatement(checkout);

            checkoutPs.setInt(1, id);
            checkoutPs.executeUpdate();

            String updateRoom = "UPDATE rooms SET is_available=true WHERE room_number=?";
            PreparedStatement roomPs = con.prepareStatement(updateRoom);

            roomPs.setInt(1, roomNo);
            roomPs.executeUpdate();

            con.commit();
            con.setAutoCommit(true);

            System.out.println("Checkout Successful.");

        } catch (SQLException e) {

            try {
                con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }
}