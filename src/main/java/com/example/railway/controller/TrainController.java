package com.example.railway.controller;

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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.railway.entity.Train;
import com.example.railway.serviceimp.TrainImp;
@Controller
@RequestMapping("/train")
public class TrainController {

	@Autowired
	TrainImp trainService;

	@GetMapping("/manage")
    public String manageTrains(Model model) {
        List<Train> trains = trainService.getAllTrains();  // Fetching all trains from the service
        model.addAttribute("trains", trains);  // Adding the trains list to the model
        return "managetrain";  // Return the Thymeleaf template name
    }

    @GetMapping("/{trainId}")
    public ResponseEntity<Train> getTrainById(@PathVariable Long trainId) {
    	Train train= trainService.getTrainById(trainId);
    	return new ResponseEntity<>(train, HttpStatus.OK);
    }

    
    @GetMapping("/addtrain")
    public String showAddTrainForm(@RequestParam(value = "trainId", required = false) Long trainId, Model model) {
        if (trainId != null) {
            Train train = trainService.getTrainById(trainId);
            model.addAttribute("train", train);
        } else {
            model.addAttribute("train", new Train());
        }
        return "train";
    }

    @PostMapping("/addtrain")
    public String saveTrain1(@ModelAttribute Train train) {
        if (train.getTrainId() != null) {
            trainService.updateTrain(train.getTrainId(), train);
        } else {
            trainService.saveTrain(train);
        }
        return "redirect:/train/manage";
    }

    @GetMapping("/delete/{trainId}")
    public String deleteTrain(@PathVariable Long trainId) {
        trainService.deleteTrain(trainId);
        return "redirect:/train/manage";
    }

}
