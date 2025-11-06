package com.eventmanagement.repository;

import com.eventmanagement.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    
    List<Event> findByDateAfterOrderByDateAsc(LocalDateTime date);
    
    List<Event> findByAvailableSeatsGreaterThan(Integer seats);
}