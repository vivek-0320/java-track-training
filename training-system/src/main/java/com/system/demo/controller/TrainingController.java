package com.system.demo.controller;

import com.system.demo.dto.TrainingRequest;
import com.system.demo.service.ITrainingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trainings")
public class TrainingController {

    private final ITrainingService trainingService;

    @Autowired
    public TrainingController(ITrainingService trainingService) {
        this.trainingService = trainingService;
    }

    @GetMapping
    public ResponseEntity<?> getTrainings() {
        return ResponseEntity.ok(trainingService.getAll());
    }

    @PostMapping
    public ResponseEntity<?> createTraining(@RequestBody TrainingRequest request) {
        return ResponseEntity.ok(trainingService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTraining(@PathVariable Long id) {
        return ResponseEntity.ok(trainingService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTraining(@PathVariable Long id, @RequestBody TrainingRequest request) {
        return ResponseEntity.ok(trainingService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTraining(@PathVariable Long id) {
        return ResponseEntity.ok().body(trainingService.delete(id));
    }

    @PutMapping("/{id}/assign/{trainerName}")
    public ResponseEntity<String> put(@PathVariable Long id, @PathVariable String trainerName) {
        trainingService.assignTrainer(id, trainerName);
        return ResponseEntity.ok("Assigned");
    }
}
