package com.system.demo.dto;

public record TrainingRequest(
        String trainingName,
        String technology,
        Integer duration,
        Double fees,
        String trainerName,
        String status
) {
}
