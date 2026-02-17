package com.ozprime.lk.manager.model;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class User {
    private  Long id;
    private String username;
    private String password;
    private String role;
}
