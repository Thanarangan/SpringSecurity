package com.thana.securitysample.Service;

import com.thana.securitysample.Model.Users;
import com.thana.securitysample.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepo userrepo;
    @Autowired
    JWTservice jwtservice;

    BCryptPasswordEncoder  bCryptPasswordEncoder = new BCryptPasswordEncoder(12);

    @Autowired
    private AuthenticationManager authenticationManager;

    public void register(Users user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        userrepo.save(user);
    }

    public String verify(Users user){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
        if(authentication.isAuthenticated()) return jwtservice.generateToken(user);
        return "error";
    }
}
