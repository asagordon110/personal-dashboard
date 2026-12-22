package com.projecttheme.training.application.port.in;

import com.projecttheme.training.domain.TrainingSet;
import java.util.List;

public interface GetTodaysTrainingLog {

  List<TrainingSet> getTodaysTrainingLog();
}
