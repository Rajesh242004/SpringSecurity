package com.example.SpringSecPractice3.service;

import com.example.SpringSecPractice3.model.UserModel;
import com.example.SpringSecPractice3.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    public UserModel registerNewUser(UserModel userModel) {
        userModel.setPassword(bCryptPasswordEncoder.encode(userModel.getPassword()));
        return userRepo.save(userModel);
    }

    public String loginUser(UserModel userModel) {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(userModel.getUsername(),userModel.getPassword()));

        if(authentication.isAuthenticated()){
            return jwtService.generateToken(userModel.getUsername());
        }
        else{
            return "login failed";
        }
    }
}
