package com.kuldeep.mfa.service;

import com.kuldeep.mfa.DTO.UserLoginDto;
import com.kuldeep.mfa.DTO.UserRegisterData;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.kuldeep.mfa.Repo.googleAuthRepo;

@Service
public class GoogleAuthService {
    GoogleAuthenticator gAuth = new GoogleAuthenticator();

    @Autowired
    private googleAuthRepo googleAuthRepo;

    //gen new key for new user
    public String generateKey() {
        final GoogleAuthenticatorKey key = gAuth.createCredentials();
        return key.getKey();
    }

    //save user to db
    public void addUser (UserRegisterData userRegisterData) {
        googleAuthRepo.save(userRegisterData);
    }

    //check otp
    public boolean isValid(String secret,int code)
    {
        return gAuth.authorize(secret,code);
    }

    //method to login
    public String getSecretKey(UserLoginDto userLoginDto) {
        UserRegisterData userRegisterData = googleAuthRepo.findAllByUsername(userLoginDto.getUsername());
        return userRegisterData.getSecretKey();
    }
}
