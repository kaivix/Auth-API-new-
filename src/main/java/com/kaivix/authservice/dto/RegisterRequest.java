package com.kaivix.authservice.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String nickname;
    private String username;
    private String password;
    private String confirmpassword;
    private String email;


}
