package com.system.demo;

import com.system.demo.config.GlobalExceptionHandler;
import com.system.demo.config.SecurityConfig;
import com.system.demo.controller.TrainingController;
import com.system.demo.model.Training;
import com.system.demo.repository.TrainingRepository;
import com.system.demo.service.TrainingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TrainingController.class)
@Import({SecurityConfig.class, TrainingService.class, GlobalExceptionHandler.class})
class TrainingSecurityTests {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private TrainingRepository trainingRepository;

    private Training training;

    @BeforeEach
    void setUp() {
        training = new Training(1L, "Java", "Java", 10, 100.0, "Original", "Active");
        when(trainingRepository.findById(1L)).thenReturn(Optional.of(training));
    }

    @Test
    @WithMockUser(roles = "CONSULTANT")
    void consultantCanUpdateTraining() throws Exception {
        mvc.perform(put("/api/trainings/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"trainingName\":\"Updated\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.trainingName").value("Updated"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void adminCanUpdateTraining() throws Exception {
        mvc.perform(put("/api/trainings/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"trainingName\":\"Updated\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.trainingName").value("Updated"));
    }

    @Test
    @WithMockUser(roles = "STUDENT")
    void studentCannotUpdateTraining() throws Exception {
        mvc.perform(put("/api/trainings/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"trainingName\":\"Updated\"}"))
                .andExpect(status().isForbidden());
        verify(trainingRepository, never()).findById(any());
    }

    @Test
    void anonymousCannotUpdateTraining() throws Exception {
        mvc.perform(put("/api/trainings/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void adminCanAssignTrainer() throws Exception {
        when(trainingRepository.save(any(Training.class))).thenAnswer(invocation -> invocation.getArgument(0));

        mvc.perform(put("/api/trainings/1/assign/NewTrainer"))
                .andExpect(status().isOk())
                .andExpect(content().string("Assigned"));

        verify(trainingRepository).save(argThat(saved -> saved.getTrainerName().equals("NewTrainer")));
    }

    @Test
    @WithMockUser(roles = "CONSULTANT")
    void consultantCannotAssignTrainer() throws Exception {
        mvc.perform(put("/api/trainings/1/assign/NewTrainer"))
                .andExpect(status().isForbidden());
        verify(trainingRepository, never()).save(any());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void assigningTrainerToMissingTrainingReturnsNotFound() throws Exception {
        mvc.perform(put("/api/trainings/999/assign/NewTrainer"))
                .andExpect(status().isNotFound());
        verify(trainingRepository, never()).save(any());
    }
}
