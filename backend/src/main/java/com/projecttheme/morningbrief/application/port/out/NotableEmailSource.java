package com.projecttheme.morningbrief.application.port.out;

import com.projecttheme.morningbrief.domain.NotableEmail;
import java.util.List;

public interface NotableEmailSource {

  List<NotableEmail> findRecentPrimaryUnread();
}
