package com.system.demo.service;

import com.system.demo.dto.TrainingRequest;
import com.system.demo.model.Training;
import com.system.demo.repository.TrainingRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingService implements ITrainingService {

    private final TrainingRepository trainingRepository;

    @Autowired
    public TrainingService(TrainingRepository trainingRepository) {
        this.trainingRepository = trainingRepository;
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public Training create(TrainingRequest request) {
        Training newObject = new Training(null, request.trainingName(),request.technology(),request.duration(),request.fees(),request.trainerName(),request.status());
        return trainingRepository.save(newObject);
    }

    @Override
    @PreAuthorize("isAuthenticated()")
    public List<Training> getAll() {
        return trainingRepository.findAll();
    }

    @Override
    @PreAuthorize("isAuthenticated()")
    public Training getById(Long id) {
        return trainingRepository.findById(id).orElseThrow(() -> new RuntimeException("Training not found with ID-"+id));
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','CONSULTANT')")
    @Transactional
    public Training update(Long id, TrainingRequest request) {
        Training existing = getById(id);
        existing.setTrainingName(request.trainingName() == null ? existing.getTrainingName() : request.trainingName());
        existing.setTechnology(request.technology() == null ? existing.getTechnology() : request.technology());
        existing.setDuration(request.duration() == null ? existing.getDuration() : request.duration());
        existing.setFees(request.fees() == null ? existing.getFees() : request.fees());
        existing.setTrainerName(request.trainerName() == null ? existing.getTrainerName() : request.trainerName());
        existing.setStatus(request.status() == null ? existing.getStatus() : request.status());
        return existing;
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public boolean delete(Long id) {
        Training existing = getById(id);
        trainingRepository.delete(existing);
        return true;

    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public Training assignTrainer(Long id, String trainerName) {
        Training existing = getById(id);
        existing.setTrainerName(trainerName);
        return trainingRepository.save(existing);
    }
}
