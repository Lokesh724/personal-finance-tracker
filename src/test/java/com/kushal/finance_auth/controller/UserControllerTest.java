package com.kushal.finance_auth.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.kushal.finance_auth.model.User;
import com.kushal.finance_auth.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        objectMapper.registerModule(new JavaTimeModule());
    }


    @BeforeEach
    void clearDb() {
        userRepository.deleteAll(); // Clean DB before each test
    }

    @Test
    public void testRegisterUser() throws Exception {
        User user = new User();
        user.setFirstName("Kushal");
        user.setLastName("Archana");
        user.setEmail("kushal@example.com");
        user.setPhone("9876543210");
        user.setPassword("Kushal@123");

        String jsonBody = objectMapper.writeValueAsString(user);

        mockMvc.perform(
                        post("/api/auth/register")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(jsonBody)
                )
                .andExpect(status().isOk());
        // If your controller returns CREATED
    }

}
