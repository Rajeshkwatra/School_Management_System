package com.school.school_management.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.school.school_management.entity.User;
import com.school.school_management.repository.UserRepository;
import com.school.school_management.security.JwtUtil;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authManager;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    public AuthController(AuthenticationManager authManager, UserRepository userRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil){
        this.authManager = authManager; this.userRepo = userRepo; this.passwordEncoder = passwordEncoder; this.jwtUtil = jwtUtil;
    }

    record RegisterRequest(String username, String password, Set<String> roles) {}
    record AuthRequest(String username, String password) {}
    record AuthResponse(String token) {}

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req){
        if(userRepo.findByUsername(req.username()).isPresent()) return ResponseEntity.badRequest().body("exists");
        User u = new User();
        u.setUsername(req.username());
        u.setPassword(passwordEncoder.encode(req.password()));
        var roles = req.roles().stream().map(r -> com.school.school_management.entity.Role.valueOf(r)).collect(Collectors.toSet());
        u.setRoles(roles);
        userRepo.save(u);
        return ResponseEntity.ok("registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest r){
        try{
            Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(r.username(), r.password()));
            var user = userRepo.findByUsername(r.username()).get();
            var roles = user.getRoles().stream().map(Enum::name).collect(Collectors.toSet());
            String token = jwtUtil.generateToken(user.getUsername(), roles);
            return ResponseEntity.ok(new AuthResponse(token));
        } catch (BadCredentialsException e){ return ResponseEntity.status(401).body("Invalid"); }
    }
}



