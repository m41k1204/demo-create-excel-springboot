package com.example.demo.appuser.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AppUserCreationDTO {

    private String name;
    private String lastName;
    private String email;
    private String phoneNumber;
}
