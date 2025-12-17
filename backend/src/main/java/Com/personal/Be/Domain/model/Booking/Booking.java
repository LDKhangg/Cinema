package Com.personal.Be.Domain.model.Booking;

import Com.personal.Be.Domain.model.Booking.enums.BookingStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
public class Booking {
    UUID id;
    String BookingCode;
    Long showTimeId;
    UUID customerId;
    String Phone;

    BookingStatus status;

    BigDecimal totalAmount;
    BigDecimal depositPaid;

    LocalDateTime bookingDate;
    LocalDateTime expiryTime;
    List<Ticket> tickets;

    public Booking(UUID customerId,Long showTimeId,String Phone ){

        this.id = UUID.randomUUID();
        this.customerId = customerId;
        this.showTimeId = showTimeId;
        this.Phone = Phone;
        this.BookingCode = generateBookingCode();
        this.bookingDate = LocalDateTime.now();
        this.status = BookingStatus.PENDING_PAYMENT;
        this.expiryTime = this.bookingDate.plusMinutes(30);
        this.tickets = new ArrayList<>();
        this.totalAmount = BigDecimal.ZERO;
        this.depositPaid = BigDecimal.ZERO;
    }

    private String generateBookingCode(){
        return "BK-"+System.currentTimeMillis();
    }

    public void addTicket(String seatLocation,BigDecimal ticketPrice){

    }


}
