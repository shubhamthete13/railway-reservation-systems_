//package com.example.railway.controller;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ModelAttribute;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.railway.entity.Booking;
//import com.example.railway.entity.Customer;
//import com.example.railway.entity.Station;
//import com.example.railway.entity.Timetable;
//import com.example.railway.entity.Train;
//import com.example.railway.service.BookingService;
//import com.example.railway.service.CustomerService;
//import com.example.railway.service.StationService;
//import com.example.railway.service.TimetableService;
//import com.example.railway.service.TrainService;
//
//import jakarta.servlet.http.HttpSession;
//
//@Controller
//@RequestMapping("/api/bookings")
//public class BookingController {
//
//
//	
//	 private final TrainService trainService;
//	    private final TimetableService timetableService;
//	    private final BookingService bookingService;
//	    private final StationService stationService;
//	    private final CustomerService customerService;
//
//	    @Autowired
//	    public BookingController(TrainService trainService, 
//	                             TimetableService timetableService, 
//	                             BookingService bookingService,
//	                             StationService stationService, CustomerService customerService) {
//	        this.trainService = trainService;
//	        this.timetableService = timetableService;
//	        this.bookingService = bookingService;
//	        this.stationService = stationService;
//			this.customerService = customerService;
//	    }
//
//
//	    
//	    @GetMapping("/booking")
//	    public String showBookingForm(Model model, HttpSession session) {
//	        Long customerId = (Long) session.getAttribute("custId");  // Get customer ID from session
//	        if (customerId == null) {
//	            return "redirect:/login"; // Redirect to login page if no customer ID is found
//	        }
//
//	        // Fetch trains, timetables, and stations to populate the form
//	        List<Train> trains = trainService.getAllTrains();
//	        List<Timetable> timetables = timetableService.getAllTimetables();
//	        List<Station> stations = stationService.getAllStations();
//
//	        // Set the current time for departure
//	        Timetable timetable = new Timetable();
//	        timetable.setDepartureTime(LocalDateTime.now()); // Example date
//
//	        // Add attributes to the model for Thymeleaf
//	        model.addAttribute("timetable", timetable);
//	        model.addAttribute("trains", trains);
//	        model.addAttribute("timetables", timetables);
//	        model.addAttribute("stations", stations);
//	        model.addAttribute("booking", new Booking()); // Empty booking object for the form
//	        model.addAttribute("customerId", customerId); // Add customerId to the model
//
//	        return "booking"; // Return the booking form view
//	    }
//
//
//	    @GetMapping("/books/{trainId}")
//	    public String getBookingForm(@PathVariable long trainId, Model model) {	    
//	    	Train train = trainService.getTrainById(trainId);
//	        Timetable timetable = timetableService.getTimetableByTrainId(trainId);
//	        model.addAttribute("train", train);
//	        model.addAttribute("timetable", timetable);
//	        Booking booking = new Booking();
//	        model.addAttribute("booking", booking);
//	        return "bookform";
//	    }
//
////	    @PostMapping("/books/{trainId}")
////	    public String bookTicket(@PathVariable long trainId, @ModelAttribute("booking") Booking booking, Model model) {
////	        Train train = trainService.getTrainById(trainId);
////	        Timetable timetable = timetableService.getTimetableByTrainId(trainId);
////	        double totalAmount = timetable.getPrice() * booking.getNumberOfSeats();
////	        booking.setTotalAmount(totalAmount);
////	        model.addAttribute("booking", booking);
////	        model.addAttribute("train", train);
////	        model.addAttribute("timetable", timetable);
////	        return "viewbooking";
////	    }
//	    
////	    @PostMapping("/books/{trainId}")
////	    public String bookTicket(@PathVariable long trainId, @ModelAttribute("booking") Booking booking,                         @RequestParam("customerId") Long customerId, 
//// Model model) {
////	        Train train = trainService.getTrainById(trainId);
////	        Timetable timetable = timetableService.getTimetableByTrainId(trainId);
////	        double totalAmount = timetable.getPrice() * booking.getNumberOfSeats();
////	        booking.setTotalAmount(totalAmount);
////
////	        if (train.getTotalSeats() >= booking.getNumberOfSeats()) {
////	            int updatedSeats = train.getTotalSeats() - booking.getNumberOfSeats();
////	            train.setTotalSeats(updatedSeats);
////	            trainService.updateTrain(train);
////
////	            // Assign customer to the booking
////	            Customer customer = customerService.getCustomerById(customerId);
////	            if (customer == null) {
////	                // You can return an error or redirect to login page if the customer is not logged in
////	                return "redirect:/login";
////	            }//
////	            //Assuming you have a service to fetch the logged-in customer
////	            booking.setCustomer(customer);
////	            
////	            booking.setTrain(train);
////	            booking.setTimetable(timetable);
////	            booking.setBookingDate(LocalDateTime.now());
////	            bookingService.saveBooking(booking);
////
////	            model.addAttribute("booking", booking);
////	            model.addAttribute("train", train);
////	            model.addAttribute("timetable", timetable);
////	            
////	            return "viewbooking";
////	        } else {
////	            model.addAttribute("error", "Not enough seats available.");
////	            return "errorPage";
////	        }
////	    }
//
//	    @PostMapping("/books/{trainId}")
//	    public String createBooking(@RequestParam Long customerId, @RequestParam Long trainId, @RequestParam int numberOfSeats, 
//	                                @RequestParam LocalDateTime bookingDate, @RequestParam double totalAmount) {
//	        Customer customer = customerService.getCustomerById(customerId);  // Retrieve the customer by ID
//	        Train train = trainService.getTrainById(trainId);  // Get the train by ID
//	        Timetable timetable = timetableService.getTimetableById(trainId);  // Get the timetable for the selected train
//	        
//	        Booking booking = new Booking();
//	        booking.setCustomer(customer);
//	        booking.setTrain(train);
//	        booking.setTimetable(timetable);
//	        booking.setNumberOfSeats(numberOfSeats);
//	        booking.setBookingDate(bookingDate);
//	        booking.setTotalAmount(totalAmount);
//	        
//	        bookingService.saveBooking(booking);  // Save the booking
//	        return "redirect:/viewBookings";  // Redirect to view bookings page
//	    }
//
//	    @GetMapping("/viewBookings")
//	    public String viewBookings(Model model, HttpSession session) {
//	        Long customerId = (Long) session.getAttribute("custId");  // Get customer ID from session
//	        if (customerId == null) {
//	            return "redirect:/login";  // Redirect if no customer ID is found
//	        }
//	        List<Booking> bookings = bookingService.getBookingsByCustomerId(customerId);  // Get bookings for the customer
//	        model.addAttribute("bookings", bookings);
//	        return "viewBookings";  // Return the view bookings page
//	    }
//
//
//
//
//	    @GetMapping("/search")
//	    public String searchTrains() {
//	        return "booking"; 
//	    }
//
//	    @GetMapping
//	    public ResponseEntity<List<Booking>> getAllBookings() {
//	        List<Booking> bookings = bookingService.getAllBookings();
//	        return ResponseEntity.ok(bookings);
//	    }
//
//	    @GetMapping("/{bookingId}")
//	    public ResponseEntity<?> getBookingById(@PathVariable Long bookingId) {
//	        Booking booking = bookingService.getBookingById(bookingId);
//	        if (booking != null) {
//	            return ResponseEntity.ok(booking);
//	        } else {
//	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//	                                 .body("Booking not found with ID: " + bookingId);
//	        }
//	    }
//
//	    @DeleteMapping("/{bookingId}")
//	    public ResponseEntity<?> deleteBooking(@PathVariable Long bookingId) {
//	        boolean deleted = bookingService.deleteBooking(bookingId);
//	        if (deleted) {
//	            return ResponseEntity.ok("Booking deleted successfully.");
//	        } else {
//	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//	                                 .body("Booking not found with ID: " + bookingId);
//	        }
//	    }
//}
//

package com.example.railway.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.railway.entity.Booking;
import com.example.railway.entity.Customer;
import com.example.railway.entity.Station;
import com.example.railway.entity.Timetable;
import com.example.railway.entity.Train;
import com.example.railway.repository.BookingRepository;
import com.example.railway.request.BookingRequest;
import com.example.railway.service.BookingService;
import com.example.railway.service.CustomerService;
import com.example.railway.service.StationService;
import com.example.railway.service.TimetableService;
import com.example.railway.service.TrainService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/api/bookings")
public class BookingController {

    private final TrainService trainService;
    private final TimetableService timetableService;
    private final BookingService bookingService;
    private final StationService stationService;
    private final CustomerService customerService;

    @Autowired
    private HttpSession session;
    
    @Autowired
    BookingRepository bookingRepository;
    
    

    @Autowired
    public BookingController(TrainService trainService, 
                             TimetableService timetableService, 
                             BookingService bookingService,
                             StationService stationService, 
                             CustomerService customerService) {
        this.trainService = trainService;
        this.timetableService = timetableService;
        this.bookingService = bookingService;
        this.stationService = stationService;
        this.customerService = customerService;
    }

    @GetMapping("/booking")
    public String showBookingForm(Model model, HttpSession session) {
        Long custId = (Long) session.getAttribute("custId");  // Get customer ID from session
        if (custId == null) {
            return "redirect:/login"; // Redirect to login page if no customer ID is found
        }

        // Fetch trains, timetables, and stations to populate the form
        List<Train> trains = trainService.getAllTrains();
        List<Timetable> timetables = timetableService.getAllTimetables();
        List<Station> stations = stationService.getAllStations();

        // Set the current time for departure
        Timetable timetable = new Timetable();
        timetable.setDepartureTime(LocalDateTime.now()); // Example date

        // Add attributes to the model for Thymeleaf
        model.addAttribute("timetable", timetable);
        model.addAttribute("trains", trains);
        model.addAttribute("timetables", timetables);
        model.addAttribute("stations", stations);
        model.addAttribute("booking", new Booking()); // Empty booking object for the form
        model.addAttribute("custId", custId); // Add customerId to the model

        return "booking"; // Return the booking form view
    }

    
    @GetMapping("/books/{trainId}")
    public String getBookingForm(@PathVariable long trainId, Model model, HttpSession session) {
        // Get customer ID from session
        Long custId = (Long) session.getAttribute("custId");
        
        // If no customer ID is found in the session, redirect to the login page
        if (custId == null) {
            return "redirect:/login"; // Adjust to your login URL if necessary
        }

        // Fetch train and timetable details based on the trainId
        Train train = trainService.getTrainById(trainId);
        Timetable timetable = timetableService.getTimetableByTrainId(trainId);
        
        // Add the train, timetable, and booking object to the model
        model.addAttribute("train", train);
        model.addAttribute("timetable", timetable);
        
        // Initialize an empty booking object for the form
        Booking booking = new Booking();
        model.addAttribute("booking", booking);

        // Add customer ID to the model so it can be used in the view (Thymeleaf)
        model.addAttribute("custId", custId);

        return "bookform"; // Return the booking form view
    }


    
    @PostMapping("/books/{trainId}")
    public String createBooking(@PathVariable long trainId, 
                                @ModelAttribute BookingRequest bookingRequest,  
                                Model model, HttpSession session, RedirectAttributes redirectAttributes) {

        Long customerId = (Long) session.getAttribute("custId");
        if (customerId == null) {
            return "redirect:/login";  // Redirect if customer is not logged in
        }

        Customer customer = customerService.getCustomerById(customerId);
        Train train = trainService.getTrainById(trainId);

        if (customer == null || train == null) {
            model.addAttribute("error", "Invalid customer or train data.");
            return "errorPage";  
        }

        Timetable timetable = timetableService.getTimetableByTrainId(trainId);

        if (train.getTotalSeats() < bookingRequest.getNumberOfSeats()) {
            model.addAttribute("error", "Not enough seats available.");
            return "errorPage";  
        }

        // ✅ Ensure bookingDate is set before saving
        if (bookingRequest.getBookingDate() == null) {
            bookingRequest.setBookingDate(LocalDateTime.now());  // Set current timestamp if null
        }

        // Deduct seats and update train
        train.setTotalSeats(train.getTotalSeats() - bookingRequest.getNumberOfSeats());
        train.setAvailableSeats(train.getAvailableSeats()- bookingRequest.getNumberOfSeats());
        trainService.updateTrain(train);

        // Create booking
        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setTrain(train);
        booking.setTimetable(timetable);
        booking.setNumberOfSeats(bookingRequest.getNumberOfSeats());
        booking.setBookingDate(bookingRequest.getBookingDate());
        booking.setTotalAmount(bookingRequest.getTotalAmount());
        bookingService.saveBooking(booking);
        session.setAttribute("lastBookingId", booking.getBookingId());

        

        redirectAttributes.addFlashAttribute("booking", booking);

        return "redirect:/api/bookings/viewbooking/" + booking.getBookingId();  // Redirect to view booking
    }


    
    @GetMapping("/viewbooking/{bookingId}")
    public String viewBooking(@PathVariable Long bookingId, Model model) {
        Booking booking = bookingService.getBookingById(bookingId);

        if (booking == null || booking.getCustomer() == null) {  
            model.addAttribute("error", "Booking or Customer not found.");
            return "errorPage";  
        }

        model.addAttribute("booking", booking);
        model.addAttribute("customer", booking.getCustomer());  

        return "viewbooking";  
    }


    
    @GetMapping("/viewbookings")
    public String viewBookings(Model model, HttpSession session) {
        Long customerId = (Long) session.getAttribute("custId");  // Get logged-in user ID

        if (customerId == null) {
            return "redirect:/login";  // Redirect if not logged in
        }

        List<Booking> bookings = bookingService.getBookingsByCustomerId(customerId);  // Fetch all bookings

        model.addAttribute("bookings", bookings);
        
        return "viewbooking1";  // Ensure `viewbookings.html` exists
    }


    @GetMapping("/UserDashboard")
    public String userDashboard(Model model, HttpSession session) {
        Long customerId = (Long) session.getAttribute("custId");  

        if (customerId == null) {
            return "redirect:/login";  // Redirect if not logged in
        }

        Customer customer = customerService.getCustomerById(customerId);
        List<Booking> bookings = bookingService.getBookingsByCustomerId(customerId);

        model.addAttribute("customer", customer);
        model.addAttribute("bookings", bookings);

        return "UserDashboard";  // ✅ Ensure `UserDashboard.html` exists in `templates/`
    }

    
    @GetMapping("/delete/{bookingId}")
    public String deleteBooking(@PathVariable Long bookingId, HttpSession session, RedirectAttributes redirectAttributes) {
        Long customerId = (Long) session.getAttribute("custId");

        if (customerId == null) {
            return "redirect:/login";  // Redirect if user is not logged in
        }

        boolean deleted = bookingService.cancelBooking(bookingId, customerId);

        if (deleted) {
            redirectAttributes.addFlashAttribute("successMessage", "Booking canceled successfully.");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Failed to cancel booking.");
        }

        return "redirect:/viewbooking1";  // Redirect to bookings page
    }



    
    @GetMapping("/search")
    public String searchTrains() {
        return "booking"; 
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        List<Booking> bookings = bookingService.getAllBookings();
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<?> getBookingById(@PathVariable Long bookingId) {
        Booking booking = bookingService.getBookingById(bookingId);
        if (booking != null) {
            return ResponseEntity.ok(booking);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("Booking not found with ID: " + bookingId);
        }
    }
    
    
    @GetMapping("/manage")
    public String viewBookings(Model model) {
        List<Booking> bookings = bookingService.findAll();
        model.addAttribute("bookings", bookings);
        return "managebooking"; // Corresponds to the Thymeleaf HTML file
    }
    
    @GetMapping("/booking/ticket/{id}")
    public String viewTicket(@PathVariable Long id, Model model) {
        System.out.println("Fetching ticket for Booking ID: " + id);
        Booking booking = bookingService.getBookingById(id);
        
        if (booking != null) {
            model.addAttribute("booking", booking);
            return "ticket";
        } else {
            System.out.println("Booking not found for ID: " + id);
            return "redirect:/managebooking?error=BookingNotFound";
        }
    }

	
}

