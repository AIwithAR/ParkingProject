package com.softwill.demo.controller;

import com.softwill.demo.model.Parking;
import com.softwill.demo.repository.ParkingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
@CrossOrigin(origins = "*") // Allow frontend access
public class ParkingController {

    @Autowired
    private ParkingRepository parkingRepository;

    // POST API to submit parking details
    @PostMapping
    public Parking submitParking(@RequestBody Parking parking) {
        return parkingRepository.save(parking);
    }

    // GET API to fetch all parking records
    @GetMapping
    public List<Parking> getAllParking() {
        return parkingRepository.findAll();
    }
}

