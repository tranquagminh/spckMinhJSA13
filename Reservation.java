package spckMinhJSA13;
import java.sql.Date;

public class Reservation {
    private int reservationId;
    private int accId;
    private int roomId;
    private Date checkin;
    private Date checkout;

    public Reservation(int reservationId, int accId, int roomId, Date checkin, Date checkout) {
        this.reservationId = reservationId;
        this.accId = accId;
        this.roomId = roomId;
        this.checkin = checkin;
        this.checkout = checkout;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public void setAccId(int accId) {
        this.accId = accId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public void setCheckin(Date checkin) {
        this.checkin = checkin;
    }

    public void setCheckout(Date checkout) {
        this.checkout = checkout;
    }

    public int getReservationId() {
        return reservationId;
    }

    public int getAccId() {
        return accId;
    }

    public int getRoomId() {
        return roomId;
    }

    public Date getCheckin() {
        return checkin;
    }

    public Date getCheckout() {
        return checkout;
    }

    @Override
    public String toString() {
        return "Reservation[" +
                reservationId +
                ", " + accId +
                ", " + roomId +
                ", " + checkin +
                ", " + checkout +
                ']';
    }
}