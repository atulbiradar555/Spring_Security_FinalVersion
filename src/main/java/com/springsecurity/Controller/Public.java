package com.springsecurity.Controller;

import com.springsecurity.ErrorBean.CustomException;
import com.springsecurity.Model.User11;
import com.springsecurity.config.JwtUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public")
public class Public {

    @GetMapping("/welcome")
    public ResponseEntity<Object> getWelcomeMsg() {
        String name = "rahulsharma";

        return ResponseEntity.ok(name);

    }

    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JwtUtility jwtUtility;

    @PostMapping("/login")
    public ResponseEntity<Object> getLoginDetails(@RequestBody User11 user11) throws Exception {


        if (user11.getUser11Name()==null && user11.getUser11Password()==null) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "Hello bhai");


        }
        try {


            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user11.getUsername(), user11.getPassword()));
            String token = jwtUtility.generateKey(user11.getUsername());

            return ResponseEntity.ok(token);


        } catch (BadCredentialsException| UsernameNotFoundException e) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "Badcrkjhgfedential");
//            throw  new CustomException("Badcrediential bhai",HttpStatus.BAD_REQUEST);

        }


    }


}
