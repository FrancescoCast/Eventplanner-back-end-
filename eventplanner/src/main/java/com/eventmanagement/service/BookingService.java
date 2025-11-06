package com.eventmanagement.service;

import com.eventmanagement.dto.BookingRequest;
import com.eventmanagement.model.Booking;
import com.eventmanagement.model.Event;
import com.eventmanagement.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private EventService eventService;
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public List<Booking> getBookingsByEventId(Long eventId) {
        return bookingRepository.findByEventId(eventId);
    }
    
    public List<Booking> getBookingsByEmail(String email) {
        return bookingRepository.findByEmail(email);
    }
    
    @Transactional
    public Booking createBooking(BookingRequest request) {
        // Check if booking already exists
        if (bookingRepository.existsByEventIdAndEmail(request.getEventId(), request.getEmail())) {
            throw new RuntimeException("You have already booked this event");
        }
        
        // Check if event exists and has available seats
        Optional<Event> eventOpt = eventService.getEventById(request.getEventId());
        if (eventOpt.isEmpty()) {
            throw new RuntimeException("Event not found");
        }
        
        Event event = eventOpt.get();
        if (event.getAvailableSeats() <= 0) {
            throw new RuntimeException("No available seats for this event");
        }
        
        // Decrease available seats
        if (!eventService.decreaseAvailableSeats(request.getEventId())) {
            throw new RuntimeException("Unable to book event");
        }
        
        // Create booking
        Booking booking = new Booking(
            request.getEventId(),
            request.getUserName(),
            request.getEmail()
        );
        
        return bookingRepository.save(booking);
    }
    
    @Transactional
    public void deleteBooking(Long id) {
        Optional<Booking> bookingOpt = bookingRepository.findById(id);
        if (bookingOpt.isPresent()) {
            Booking booking = bookingOpt.get();
            eventService.increaseAvailableSeats(booking.getEventId());
            bookingRepository.deleteById(id);
        } else {
            throw new RuntimeException("Booking not found");
        }
    }
}