package com.projecttheme.yearly.application.port.out;

import com.projecttheme.yearly.domain.FocusBucket;
import java.util.List;

public interface FocusBucketRepository {

  List<FocusBucket> findAllForYear(int year);

  FocusBucket add(FocusBucket bucket);
}
