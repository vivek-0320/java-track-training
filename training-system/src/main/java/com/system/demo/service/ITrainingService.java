package com.system.demo.service;

import com.system.demo.dto.TrainingRequest;
import com.system.demo.model.Training;

import java.util.List;
import java.util.Optional;

public interface ITrainingService {
    Training create(TrainingRequest request);

    List<Training> getAll();

    Training getById(Long id);

    Training update(Long id, TrainingRequest request);

    boolean delete(Long id);

    Training assignTrainer(Long id, String trainerName);
}
