package com.userregistrationsystem.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.userregistrationsystem.dto.User;
import com.userregistrationsystem.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Arrays;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(UserRegistrationController.class)
public class UserRegistrationControllerIntegrationTest 
  {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllUsers_ReturnsListOfUsers() throws Exception
    {
        User user1 = new User("Ravi Kant Soni", "Lashkariganj", "ravi@example.com");
        user1.setId(1L);

        User user2 = new User("John Doe", "New York", "john@example.com");
        user2.setId(2L);

        when(userService.findAllUsers()).thenReturn(Arrays.asList(user1, user2));

        mockMvc.perform(get("/api/user/")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*]", hasSize(2)))
                .andExpect(jsonPath("$[0].name", is("Ravi Kant Soni")))
                .andExpect(jsonPath("$[1].name", is("John Doe")));
    }

    
    @Test
    void getUserById_ReturnsUser() throws Exception
    {
        User user = new User("Ravi Kant Soni", "Lashkariganj", "ravi@example.com");
        user.setId(1L);
  
        when(userService.findByUserId(1L)).thenReturn(user);

        mockMvc.perform(get("/api/user/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Ravi Kant Soni")))
                .andExpect(jsonPath("$.email", is("ravi@example.com")));
    }

    
    @Test
    void createUser_ReturnsCreated() throws Exception
    {
        User newUser = new User("New User", "New Address", "new@example.com");
        User savedUser = new User("New User", "New Address", "new@example.com");
        savedUser.setId(3L);

        when(userService.isUserExist(any(User.class))).thenReturn(false);
        when(userService.saveUser(any(User.class))).thenReturn(savedUser);

        mockMvc.perform(post("/api/user/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newUser)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(3)))
                .andExpect(jsonPath("$.email", is("new@example.com")));
    }

    
    @Test
    void deleteUser_ReturnsNoContent() throws Exception {
        doNothing().when(userService).deleteUser(1L);

        mockMvc.perform(delete("/api/user/{id}", 1L))
                .andExpect(status().isOk());
    }
}
