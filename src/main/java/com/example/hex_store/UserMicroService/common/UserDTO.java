package com.example.hex_store.UserMicroService.common;


import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode //useful for comparison and making sure objects are not duplicate
@AllArgsConstructor
public class UserDTO {

    private String userName;
    private String email;
    private Integer id;

    /*METHODS */

    //constructor replaced by Lombok @AllArgsConstructor

}
