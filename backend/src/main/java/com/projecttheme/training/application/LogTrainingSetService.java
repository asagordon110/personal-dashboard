package com.projecttheme.training.application;

import com.projecttheme.training.application.port.in.LogTrainingSet;
import com.projecttheme.training.application.port.out.TrainingSetRepository;
import com.projecttheme.training.domain.TrainingSet;
import org.springframework.stereotype.Service;

@Service
public class LogTrainingSetService implements LogTrainingSet {

  private final TrainingSetRepository trainingSetRepository;

  public LogTrainingSetService(TrainingSetRepository trainingSetRepository) {
    this.trainingSetRepository = trainingSetRepository;
  }

  @Override
  public TrainingSet logTrainingSet(TrainingSet set) {
    trainingSetRepository.save(set);
    return set;
  }
}
