package com.example.vehicule.controller;

import com.example.vehicule.auth.JwtUtil;
import com.example.vehicule.modele.User;
import com.example.vehicule.repository.UserDAO;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

@RestController
@AllArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private UserDAO userDAO;
    private JwtUtil jwtUtil;

   @PostMapping("/auth/login")
    public String login(String mail, String password)  {
        try {
            Authentication authentication =
                    authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(mail, password));
            User user = userDAO.findByEmail(mail);
    
            String token = jwtUtil.createToken(user);
            return token;

        }catch (Exception e){
            return e.getMessage();
        }
    }


}
