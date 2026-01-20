package com.example.railway.serviceimp;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.railway.entity.Booking;
import com.example.railway.entity.Train;
import com.example.railway.repository.BookingRepository;
import com.example.railway.service.BookingService;
import com.example.railway.service.TrainService;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private TrainService trainService;

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId).orElse(null);
    }

    public Booking saveBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    public boolean deleteBooking(Long bookingId) {
        Optional<Booking> booking = bookingRepository.findById(bookingId);
        if (booking.isPresent()) {
            bookingRepository.deleteById(bookingId);
            return true;
        }
        return false;
    }

	@Override
	public void updateBooking(Long bookingId, Booking booking) {
		
		
	}

	@Override
	public List<Booking> getBookingsByCustomerId(Long customerId) {
	    return bookingRepository.findByCustomer_CustId(customerId);  // Query the database for bookings of this customer
	}
	
	@Override
	public boolean cancelBooking(Long bookingId, Long customerId) {
	    Booking booking = bookingRepository.findById(bookingId).orElse(null);

	    if (booking == null || !booking.getCustomer().getCustomerId().equals(customerId)) {
	        return false;  // Booking not found or not owned by the customer
	    }

	    // Restore the train seats when canceling
	    Train train = booking.getTrain();
	    train.setTotalSeats(train.getTotalSeats() + booking.getNumberOfSeats());
	    train.setAvailableSeats(train.getAvailableSeats() + booking.getNumberOfSeats());
	    trainService.updateTrain(train);

	    bookingRepository.delete(booking);
	    return true;
	}

	@Override
	public List<Booking> findAll() {
		return bookingRepository.findAll();
	}


	
}
