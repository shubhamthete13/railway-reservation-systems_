package com.example.railway.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.railway.entity.Station;
import com.example.railway.entity.Timetable;
import com.example.railway.entity.Train;
import com.example.railway.service.StationService;
import com.example.railway.service.TimetableService;
import com.example.railway.service.TrainService;

@Controller
@RequestMapping("/timetable")
public class TimetableController {

	  private final TrainService trainService;
	    private final StationService stationService;
	    private final TimetableService timetableService;

	    @Autowired
	    public TimetableController(TrainService trainService, StationService stationService, TimetableService timetableService) {
	        this.trainService = trainService;
	        this.stationService = stationService;
	        this.timetableService = timetableService;
	    }
	
	@GetMapping("/manage")
    public String manageTimetables(Model model) {
        List<Timetable> timetables = timetableService.getAllTimetables();  // Fetching all timetables from the service
        model.addAttribute("timetables", timetables);  // Adding the timetables list to the model
        return "managetimetable";  // Return the Thymeleaf template name
    }

    // Get timetable by ID
    @GetMapping("/{timetableId}")
    public ResponseEntity<Timetable> getTimetableById(@PathVariable Long timetableId) {
        Timetable timetable = timetableService.getTimetableById(timetableId);
        return new ResponseEntity<>(timetable, HttpStatus.OK);
    }

    // Show the form for adding or editing a timetable
    @GetMapping("/addtimetable")
    public String showAddTimetableForm(@RequestParam(value = "timetableId", required = false) Long timetableId, Model model) {
        if (timetableId != null) {
            Timetable timetable = timetableService.getTimetableById(timetableId);
            model.addAttribute("timetable", timetable);
        } else {
            model.addAttribute("timetable", new Timetable());
        }

        // ✅ Add train and station lists to the model
        List<Train> trains = trainService.getAllTrains();
        List<Station> stations = stationService.getAllStations();

        model.addAttribute("trains", trains);
        model.addAttribute("stations", stations);

        return "timetable";  
    }


    // Save or update timetable
    @PostMapping("/addtimetable")
    public String saveTimetable(@ModelAttribute Timetable timetable) {
        if (timetable.getTimetableId() != null) {
            timetableService.updateTimetable(timetable.getTimetableId(), timetable);
        } else {
            timetableService.saveTimetable(timetable);
        }
        return "redirect:/timetable/manage";  // Redirect to the timetable management page
    }

    // Delete timetable by ID
    @GetMapping("/delete/{timetableId}")
    public String deleteTimetable(@PathVariable Long timetableId) {
        timetableService.deleteTimetable(timetableId);
        return "redirect:/timetable/manage";  // Redirect to the timetable management page
    }

//    @GetMapping("/gettimetable")
//    public ResponseEntity<List<Timetable>> getAllTimetables() {
//    	List<Timetable> timetables= (List<Timetable>) timetableService.getAllTimetables();
//		return new ResponseEntity<>(timetables, HttpStatus.OK);
//    }
//
//    @GetMapping("/{timetableId}")
//    public ResponseEntity<Timetable> getTimetableById(@PathVariable Long timetableId) {
//        Timetable timetable=timetableService.getTimetableById(timetableId);
//        return new ResponseEntity<>(timetable, HttpStatus.OK);
//    }
//
//    @PostMapping("/addtimetable")
//    public ResponseEntity<Timetable> saveTimetable(@RequestBody Timetable timetable) {
//        return ResponseEntity.ok(timetableService.saveTimetable(timetable));
//    }
//
//    @DeleteMapping("/{timetableId}")
//    public ResponseEntity<String> deleteTimetable(@PathVariable Long timetableId) {
//        timetableService.deleteTimetable(timetableId);
//        return ResponseEntity.ok("Station deleted successfully.");
//    }
	
    
    
	
	
}
