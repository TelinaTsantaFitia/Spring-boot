package api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final List<Booking> bookings = new ArrayList<>();

    @GetMapping
    public List<Booking> getAllBooking() {
        return bookings;
    }

    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Booking newBooking) {

        int roomNum = newBooking.getRoom().getNumber();
        if (roomNum < 1 || roomNum > 9) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error : The room number must be between 1 and 9");
        }

        for (Booking b : bookings) {
            if (b.getRoom().getNumber() == roomNum &&
                    b.getBookingDate().equals(newBooking.getBookingDate())) {

                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("The room is no longer available for this date.");
            }
        }

        bookings.add(newBooking);
        return ResponseEntity.ok(bookings);
    }
}