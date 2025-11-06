package com.eventmanagement.repository;

import com.eventmanagement.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByEventId(Long eventId);
    
    List<Booking> findByEmail(String email);
    
    Optional<Booking> findByEventIdAndEmail(Long eventId, String email);
    
    boolean existsByEventIdAndEmail(Long eventId, String email);
}