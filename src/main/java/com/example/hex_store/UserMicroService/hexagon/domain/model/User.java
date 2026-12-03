package com.example.hex_store.UserMicroService.hexagon.domain.model;

import jakarta.validation.constraints.*;

public class User {
    private Integer id;
    @NotEmpty //includes NotNull
    private String userName;
    @Email(message = "A valid email format is to be used")
    private String email;
    @Size(min=1,max = 20,message = "password has to be greater than 1 and smaller than 21")
    @NotEmpty(message = "Password is required")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$",
            message = "Must contain at least: a number, a capital letter, a lowercase letter")   //lookahead assertions used. Ref: https://developer.mozilla.org/en-US/docs/Web/JavaScript/Reference/Regular_expressions/Lookahead_assertion
    private String password;

}
