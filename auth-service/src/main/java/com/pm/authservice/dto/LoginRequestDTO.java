package com.pm.authservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginRequestDTO {
    public static String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @NotBlank(message = "L'email est obligatoir")
    @Email(message = "L'email devrait etre un adresse mail valide")
    private static String email;

    @NotBlank(message = "mot est obligatoire")
    @Size(min = 8, message = "Mot de passe doit etre au moins 8 caracteres")
    private String password;



}
