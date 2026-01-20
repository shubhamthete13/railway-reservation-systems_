package com.example.railway.service;

import java.util.List;

import com.example.railway.entity.Booking;

public interface BookingService {
	 	List<Booking> getAllBookings();
	    Booking getBookingById(Long bookingId);
	    Booking saveBooking(Booking booking);
	    boolean deleteBooking(Long bookingId);
		void updateBooking(Long bookingId, Booking booking);
		List<Booking> getBookingsByCustomerId(Long customerId);
		boolean cancelBooking(Long bookingId, Long customerId);
//		void deleteBooking(long bookingId);
		List<Booking> findAll();
		
}
