package com.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    @NotNull
    private Long id;
    private String username;
    private String password;
    private String role;

    private String firstName;
    private String lastName;
    private String phoneNumber;

    private String houseNo;
    private String street;
    private String city;
    private String state;
    private String postalCode;
    private String country;

}
