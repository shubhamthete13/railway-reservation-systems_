package com.example.railway.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.railway.entity.Station;
import com.example.railway.service.StationService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@Controller
@RequestMapping("/station")
public class StationController {

	@Autowired
	StationService stationService;
	
	 @GetMapping("/manage")
	    public String manageStations(Model model) {
	        List<Station> stations = stationService.getAllStations();
	        model.addAttribute("stations", stations);
	        return "managestation";
	    }

	    @GetMapping("/{stationId}")
	    public ResponseEntity<Station> getStationById(@PathVariable Long stationId) {
	        Station station = stationService.getStationById(stationId);
	        return new ResponseEntity<>(station, HttpStatus.OK);
	    }

	    @GetMapping("/addstation")
	    public String showAddStationForm(@RequestParam(value = "stationId", required = false) Long stationId, Model model) {
	        if (stationId != null) {
	            Station station = stationService.getStationById(stationId);
	            model.addAttribute("station", station);
	        } else {
	            model.addAttribute("station", new Station());
	        }
	        return "station";
	    }

	    @PostMapping("/addstation")
	    public String saveStation(@ModelAttribute Station station) {
	        if (station.getStationId() != null) {
	            stationService.updateStation(station.getStationId(), station);
	        } else {
	            stationService.saveStation(station);
	        }
	        return "redirect:/station/manage";
	    }

	    @GetMapping("/delete/{stationId}")
	    public String deleteStation(@PathVariable Long stationId) {
	        stationService.deleteStation(stationId);
	        return "redirect:/station/manage";
	    }
}
