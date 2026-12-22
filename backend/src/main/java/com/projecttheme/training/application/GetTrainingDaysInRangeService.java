package com.projecttheme.training.application;

import com.projecttheme.training.application.port.in.GetTrainingDaysInRange;
import com.projecttheme.training.application.port.out.TrainingSetRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GetTrainingDaysInRangeService implements GetTrainingDaysInRange {

  private final TrainingSetRepository trainingSetRepository;

  public GetTrainingDaysInRangeService(TrainingSetRepository trainingSetRepository) {
    this.trainingSetRepository = trainingSetRepository;
  }

  @Override
  public List<LocalDate> getTrainingDaysInRange(LocalDate start, LocalDate end) {
    return trainingSetRepository.findDistinctSessionDatesBetween(start, end);
  }
}
