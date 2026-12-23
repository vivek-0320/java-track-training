package com.system.demo;

import com.system.demo.model.Training;
import com.system.demo.repository.TrainingRepository;
import com.system.demo.service.ITrainingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class TrainingSystemApplicationTests {

	@Autowired
	private TrainingRepository trainingRepository;

	@Autowired
	private ITrainingService trainingService;

	@Test
	void contextLoads() {
	}

	@Test
	@WithMockUser(roles = "ADMIN")
	void assigningTrainerPersistsChange() {
		Training training = trainingRepository.saveAndFlush(
				new Training(null, "Assignment test", "Java", 1, 1.0, "Original", "Active"));
		try {
			trainingService.assignTrainer(training.getTrainingId(), "NewTrainer");

			Training reloaded = trainingRepository.findById(training.getTrainingId()).orElseThrow();
			assertEquals("NewTrainer", reloaded.getTrainerName());
		} finally {
			trainingRepository.deleteById(training.getTrainingId());
		}
	}

}
