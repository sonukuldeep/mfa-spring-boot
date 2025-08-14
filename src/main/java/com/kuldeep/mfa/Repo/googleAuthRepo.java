package com.kuldeep.mfa.Repo;

import com.kuldeep.mfa.DTO.UserRegisterData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface googleAuthRepo extends JpaRepository<UserRegisterData, Long> {
    UserRegisterData findAllByUsername(String username);
}
