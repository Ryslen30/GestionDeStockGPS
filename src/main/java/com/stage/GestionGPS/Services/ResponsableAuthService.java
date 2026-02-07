package com.stage.GestionGPS.Services;

import com.stage.GestionGPS.Entities.Responsable;
import com.stage.GestionGPS.Repositories.ResponsableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ResponsableAuthService implements UserDetailsService {

    @Autowired
    private ResponsableRepository responsableRepository;

    @Override
    public UserDetails loadUserByUsername(String codeBureau) throws UsernameNotFoundException {
        Responsable responsable = responsableRepository.findById(codeBureau)
                .orElseThrow(() -> new UsernameNotFoundException("Invalid credentials"));
                System.out.println("invalid credentials 1");

        return new User(
                responsable.getCodeBureau(),
                responsable.getPassword(),
                new ArrayList<>()
        );
    }
}