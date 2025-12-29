package com.rungroop.web.service;

import com.rungroop.web.dto.ClubDto;
import com.rungroop.web.dto.RegistrationDto;
import com.rungroop.web.model.UserEntity;
import jakarta.validation.constraints.NotEmpty;

public interface UserService {
    void saveUser(RegistrationDto registrationDto);
    UserEntity findByEmail(String email);

    UserEntity findByUsername(String username);

    void joinClub(UserEntity user, ClubDto club);
}
