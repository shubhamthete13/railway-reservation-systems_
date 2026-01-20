package com.example.railway.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.railway.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

	List<Booking> findByCustomer_CustId(Long customerId);
    // Custom queries can be added here if needed
	void deleteById(Long bookingId);  
	@Query("SELECT b FROM Booking b LEFT JOIN FETCH b.customer WHERE b.bookingId = :bookingId")
	Optional<Booking> findByIdWithCustomer(@Param("bookingId") Long bookingId);

	
}
