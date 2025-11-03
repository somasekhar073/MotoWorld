package com.motoworld.motoworld_backend.service;

import com.motoworld.motoworld_backend.entity.Booking;
import com.motoworld.motoworld_backend.repo.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    // ✅ This connects to the database
    private final BookingRepository bookingRepository;

    // ✅ Get all bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // ✅ Get booking by ID
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    // ✅ Create a new booking
    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    // ✅ Update existing booking
    public Booking updateBooking(Long id, Booking updatedBooking) {
        return bookingRepository.findById(id)
                .map(existingBooking -> {
                   
                    return bookingRepository.save(existingBooking);
                })
                .orElse(null);
    }

    // ✅ Delete booking (true if deleted, false if not found)
    public boolean deleteBooking(Long id) {
        if (bookingRepository.existsById(id)) {
            bookingRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
