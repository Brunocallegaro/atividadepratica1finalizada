package com.demoapp.demo.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import com.demoapp.demo.dto.EmailDTO;
import com.demoapp.demo.dto.ErrorResponse;
import com.demoapp.demo.dto.UserDTO;
import com.demoapp.demo.model.User;
import com.demoapp.demo.service.UserService;

public class AuthControllerTest {

    @Test
    void shouldAcceptValidSignup() {
        UserService service = mock(UserService.class);

        when(service.isEmailValid("teste@email.com")).thenReturn(true);
        when(service.isPasswordValid("Senha@123")).thenReturn(true);
        when(service.findByEmail("teste@email.com")).thenReturn(null);

        AuthController controller = new AuthController(service);

        ResponseEntity<?> response =
                controller.signup(new UserDTO("teste@email.com", "Senha@123"));

        assertNotEquals(422, response.getStatusCode().value());
    }

    @Test
    void shouldReturnUserNotFoundWhenEmailDoesNotExist() {
        UserService service = mock(UserService.class);

        when(service.isEmailValid("abc@email.com")).thenReturn(true);
        when(service.findByEmail("abc@email.com")).thenReturn(null);

        AuthController controller = new AuthController(service);

        ResponseEntity<?> response =
                controller.resetPassword(new EmailDTO("abc@email.com"));

        assertEquals(404, response.getStatusCode().value());
    }

    @Test
    void shouldReturnEmailAlreadyRegisteredMessage() {
        UserService service = mock(UserService.class);

        User user = new User();
        user.setEmail("teste@email.com");

        when(service.isEmailValid("teste@email.com")).thenReturn(true);
        when(service.isPasswordValid("Senha@123")).thenReturn(true);
        when(service.findByEmail("teste@email.com")).thenReturn(user);

        AuthController controller = new AuthController(service);

        ResponseEntity<?> response =
                controller.signup(new UserDTO("teste@email.com", "Senha@123"));

        ErrorResponse error = (ErrorResponse) response.getBody();

        assertEquals("E-mail já cadastrado", error.getMessage());
    }
}