package com.projecttheme.training.application.port.in;

import java.time.LocalDate;
import java.util.List;

public interface GetTrainingDaysInRange {

  List<LocalDate> getTrainingDaysInRange(LocalDate start, LocalDate end);
}
