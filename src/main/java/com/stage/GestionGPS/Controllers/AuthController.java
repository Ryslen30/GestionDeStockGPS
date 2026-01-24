package com.stage.GestionGPS.Controllers;

import com.stage.GestionGPS.Entities.Responsable;
import com.stage.GestionGPS.Repositories.ResponsableRepository;
import com.stage.GestionGPS.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private ResponsableRepository responsableRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    // ⚠️ USE THIS ONCE, THEN DELETE!
    @PostMapping("/setup")
    public ResponseEntity<?> setupResponsable(@RequestBody SetupRequest request) {
        if (responsableRepository.existsById(request.getCodeBureau())) {
            return ResponseEntity.badRequest().body("Responsable already exists!");
        }

        Responsable responsable = new Responsable();
        responsable.setCodeBureau(request.getCodeBureau());
        responsable.setPassword(passwordEncoder.encode(request.getPassword()));
        responsableRepository.save(responsable);

        return ResponseEntity.ok("✅ Responsable created!");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getCodeBureau(), request.getPassword())
            );

            String token = jwtUtil.generateToken(request.getCodeBureau());

            return ResponseEntity.ok(new LoginResponse(
                    "Login successful",
                    request.getCodeBureau(),
                    token
            ));

        } catch (Exception e) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}

class SetupRequest {
    private String codeBureau;
    private String password;

    public String getCodeBureau() { return codeBureau; }
    public void setCodeBureau(String codeBureau) { this.codeBureau = codeBureau; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

class LoginRequest {
    private String codeBureau;
    private String password;

    public String getCodeBureau() { return codeBureau; }
    public void setCodeBureau(String codeBureau) { this.codeBureau = codeBureau; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

class LoginResponse {
    private String message;
    private String codeBureau;
    private String token;

    public LoginResponse(String message, String codeBureau, String token) {
        this.message = message;
        this.codeBureau = codeBureau;
        this.token = token;
    }

    public String getMessage() { return message; }
    public String getCodeBureau() { return codeBureau; }
    public String getToken() { return token; }
}