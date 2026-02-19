package com.stage.GestionGPS.Controllers;


import com.stage.GestionGPS.Entities.Affectation;
import com.stage.GestionGPS.Entities.Direction;
import com.stage.GestionGPS.Repositories.DirectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/directions")
@CrossOrigin(origins = "*")
public class DirectionController {

    @Autowired
    private DirectionRepository directionRepository;


    @GetMapping("/all")
    public List<Direction> getAllDirections() {
        return directionRepository.findAll();
    }
}
