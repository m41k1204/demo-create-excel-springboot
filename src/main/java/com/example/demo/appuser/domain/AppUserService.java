package com.example.demo.appuser.domain;

import com.example.demo.appuser.dto.AppUserCreationDTO;
import com.example.demo.appuser.dto.AppUserResponseDTO;
import com.example.demo.appuser.infrastructure.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppUserService {

    private final AppUserRepository appUserRepository;

    public AppUser create(AppUserCreationDTO dto) {
        AppUser appUser = new AppUser();
        appUser.setEmail(dto.getEmail());
        appUser.setName(dto.getName());
        appUser.setLastName(dto.getLastName());
        appUser.setPhoneNumber(dto.getPhoneNumber());
        return appUserRepository.save(appUser);
    }

    public AppUserResponseDTO findAll() {
        List<AppUser> appusers =  appUserRepository.findAll();
        return new AppUserResponseDTO(appusers);
    }
}
