package com.projecttheme.training.application;

import com.projecttheme.training.application.port.in.GetDeloadStatus;
import com.projecttheme.training.domain.DeloadSchedule;
import org.springframework.stereotype.Service;

@Service
public class GetDeloadStatusService implements GetDeloadStatus {

  private final DeloadSchedule deloadSchedule;

  public GetDeloadStatusService(DeloadSchedule deloadSchedule) {
    this.deloadSchedule = deloadSchedule;
  }

  @Override
  public boolean isDeloadWeek(int weekNumber) {
    return deloadSchedule.isDeloadWeek(weekNumber);
  }
}
