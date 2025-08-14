package com.kuldeep.mfa.Controller;

import com.kuldeep.mfa.DTO.UserLoginDto;
import com.kuldeep.mfa.DTO.UserRegisterData;
import com.kuldeep.mfa.DTO.UserRegisterDto;
import com.kuldeep.mfa.service.GoogleAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GoogleAuthController {

    @Autowired
    private GoogleAuthService gAuth;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserRegisterDto userRegisterDto) {
        UserRegisterData userRegisterData = new UserRegisterData();
        try {
            String secretKey = gAuth.generateKey();
            userRegisterData.setUsername(userRegisterDto.getUsername());
            userRegisterData.setPassword(userRegisterDto.getPassword());
            userRegisterData.setSecretKey(secretKey);

            gAuth.addUser(userRegisterData);
            return ResponseEntity.ok("User Added");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body(e.getMessage());
        }

    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserLoginDto userLoginDto) {
        String key = gAuth.getSecretKey(userLoginDto);
        boolean isValid = gAuth.isValid(key, userLoginDto.getCode());
        if (key.isEmpty()) {
            return ResponseEntity.status(403).body("User does not exist");
        }
        if (isValid) {
            return ResponseEntity.ok("User login successful");
        } else {
            return ResponseEntity.status(401).body("Unauthorized");
        }

    }

}
