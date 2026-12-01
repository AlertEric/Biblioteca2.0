package com.biblioteca.controller.cadlogin;

import com.biblioteca.dto.LoginRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/login")
public class LoginController {

    @PostMapping
    public ResponseEntity<Void> loginUsuario(@RequestBody LoginRequest login){

        final Logger LOGGER =LoggerFactory.getLogger(LoginController.class);

        LOGGER.info("Digite seu Login");


        LOGGER.info("Digite sua senha");



    }


    public LoginController() {
    }
    
}
