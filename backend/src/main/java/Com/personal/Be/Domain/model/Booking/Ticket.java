package Com.personal.Be.Domain.model.Booking;

import Com.personal.Be.Domain.exception.BusinessRuleException;
import Com.personal.Be.Domain.model.Booking.enums.TicketType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.UUID;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    UUID id;
    String seatLocation;
    BigDecimal ticketPrice;
    TicketType TicketType;
    boolean isCheckedIn = false;
    String qrCodeData;

    void markAsCheckedIn(){
        if (this.isCheckedIn) {
            throw new BusinessRuleException("Ticket has already been checked in.");
        }
        this.isCheckedIn = true;
    }
    BigDecimal getTicketPrice(){
        return ticketPrice;
    }
    boolean isAvailableForCheckIn(){
        if (!isCheckedIn) {
            throw new BusinessRuleException("Ticket has already been checked in.");
        }
        return true;
    }
    boolean isForSeat(String seatRef){
        return seatLocation.equals(seatRef);
    }

}
