package com.stage.GestionGPS.Services;

import com.stage.GestionGPS.Entities.Responsable;
import com.stage.GestionGPS.Repositories.ResponsableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResponsableServiceImpl implements IResponsableService{

    @Autowired
    private ResponsableRepository responsableRepository;

    @Override
    public List<Responsable> getResponsables() {
       return responsableRepository.findAll();
    }
}
