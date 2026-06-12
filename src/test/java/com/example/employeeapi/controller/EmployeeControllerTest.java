package com.example.employeeapi.controller;

import com.example.employeeapi.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeRepository repository;

    @BeforeEach
    void setUp() {
        repository.clear();
    }

    @Test
    void shouldCreateEmployee() throws Exception {
        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Ivan",
                                  "surname": "Petrov",
                                  "passportNumber": "AB1234567",
                                  "passportDate": "2020-01-15",
                                  "salary": 120000
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Ivan"))
                .andExpect(jsonPath("$.surname").value("Petrov"))
                .andExpect(jsonPath("$.passportNumber").value("AB1234567"))
                .andExpect(jsonPath("$.passportDate").value("2020-01-15"))
                .andExpect(jsonPath("$.salary").value(120000));
    }

    @Test
    void shouldUpdateSalary() throws Exception {
        createEmployee();

        mockMvc.perform(patch("/api/employees/1/salary")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "salary": 150000
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.salary").value(150000))
                .andExpect(jsonPath("$.passportNumber").value("AB1234567"));
    }

    @Test
    void shouldUpdatePassport() throws Exception {
        createEmployee();

        mockMvc.perform(patch("/api/employees/1/passport")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "passportNumber": "CD7654321",
                                  "passportDate": "2024-03-20"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.passportNumber").value("CD7654321"))
                .andExpect(jsonPath("$.passportDate").value("2024-03-20"));
    }

    @Test
    void shouldReturnNotFoundForUnknownEmployee() throws Exception {
        mockMvc.perform(get("/api/employees/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.details", hasItem("Employee with id 404 was not found")));
    }

    @Test
    void shouldValidateCreateRequest() throws Exception {
        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "",
                                  "surname": "Petrov",
                                  "passportNumber": "AB1234567",
                                  "passportDate": "2020-01-15",
                                  "salary": -1
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    private void createEmployee() throws Exception {
        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Ivan",
                                  "surname": "Petrov",
                                  "passportNumber": "AB1234567",
                                  "passportDate": "2020-01-15",
                                  "salary": 120000
                                }
                                """))
                .andExpect(status().isCreated());
    }
}
