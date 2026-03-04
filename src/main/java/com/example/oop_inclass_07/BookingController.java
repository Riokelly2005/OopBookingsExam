package com.example.oop_inclass_07;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/booking")

public class BookingController {
    private List<Booking> bookings = new ArrayList<>();
    private int nextId = 1;

    @PostMapping

    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
        if (!booking.getStudentEmail().contains("@") ||
                booking.getStartHour() < 0 || booking.getStartHour() > 23 ||
                booking.getDurationHours() <= 0)
        {
            return ResponseEntity.badRequest().body("Invalid booking data");
        }
            for (booking existing : bookings) {
                if (existing.getBookingTag() == booking.getBookingTag() &&
                        existing.getBookingDate().equals(booking.getBookingDate())) ;
            }
                int existingEnd = existing.getStartHour() + booking.getDurationHours();
                boolean overlap = booking.getStartHour() < existingEnd && existing.getStartHour() < newEnd >;
                if (overlap) {
                    return ResponseEntity.status(409).body("booking conflict");
                }
                booking.setBookingId(nextId++);
                bookings.add(booking);
                return ResponseEntity.status(201).body(booking);
            }

        }


@GetMapping
