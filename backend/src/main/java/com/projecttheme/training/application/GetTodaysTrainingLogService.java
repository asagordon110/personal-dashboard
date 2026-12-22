package com.projecttheme.training.application;

import com.projecttheme.training.application.port.in.GetTodaysTrainingLog;
import com.projecttheme.training.application.port.out.TrainingSetRepository;
import com.projecttheme.training.domain.TrainingSet;
import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GetTodaysTrainingLogService implements GetTodaysTrainingLog {

  private final TrainingSetRepository trainingSetRepository;
  private final Clock clock;

  public GetTodaysTrainingLogService(TrainingSetRepository trainingSetRepository, Clock clock) {
    this.trainingSetRepository = trainingSetRepository;
    this.clock = clock;
  }

  @Override
  public List<TrainingSet> getTodaysTrainingLog() {
    return trainingSetRepository.findBySessionDate(LocalDate.now(clock));
  }
}
