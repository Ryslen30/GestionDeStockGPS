package com.stage.GestionGPS.Controllers;

import com.stage.GestionGPS.Entities.Responsable;
import com.stage.GestionGPS.Repositories.ResponsableRepository;
import com.stage.GestionGPS.Services.IResponsableService;
import com.stage.GestionGPS.Services.ResponsableServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ResponsableController {

    @Autowired
    IResponsableService responsableService;

    @GetMapping("/responsables")
    public List<Responsable> findAllResponsables() {
        return responsableService.getResponsables();
    }

}
