package com.projecttheme.weekly.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.weekly.application.port.in.GetWeeklyReview;
import com.projecttheme.weekly.application.port.out.WeeklyReviewRepository;
import com.projecttheme.weekly.domain.WeeklyNotePanel;
import com.projecttheme.weekly.domain.WeeklyReviewSummary;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import org.junit.jupiter.api.Test;

class AddWeeklyFocusEntryServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-22T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void addsAFocusEntryForTheCurrentWeekAndReturnsTheUpdatedSummary() {
    FakeWeeklyReviewRepository repository = new FakeWeeklyReviewRepository();
    FakeGetWeeklyReview getWeeklyReview = new FakeGetWeeklyReview();
    AddWeeklyFocusEntryService service =
        new AddWeeklyFocusEntryService(repository, getWeeklyReview, FIXED_CLOCK);

    WeeklyReviewSummary result = service.addWeeklyFocusEntry("Ship the weekly review");

    assertThat(repository.savedWeekStart).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(repository.savedPanel).isEqualTo(WeeklyNotePanel.FOCUS);
    assertThat(repository.savedText).isEqualTo("Ship the weekly review");
    assertThat(result).isSameAs(getWeeklyReview.summary);
  }

  private static final class FakeWeeklyReviewRepository implements WeeklyReviewRepository {
    LocalDate savedWeekStart;
    WeeklyNotePanel savedPanel;
    String savedText;

    @Override
    public List<String> findNoteEntries(LocalDate weekStart, WeeklyNotePanel panel) {
      throw new UnsupportedOperationException();
    }

    @Override
    public void addNoteEntry(LocalDate weekStart, WeeklyNotePanel panel, String text) {
      savedWeekStart = weekStart;
      savedPanel = panel;
      savedText = text;
    }

    @Override
    public List<String> findWins(LocalDate weekStart) {
      throw new UnsupportedOperationException();
    }

    @Override
    public void addWin(LocalDate weekStart, String text) {
      throw new UnsupportedOperationException();
    }
  }

  private static final class FakeGetWeeklyReview implements GetWeeklyReview {
    final WeeklyReviewSummary summary =
        new WeeklyReviewSummary(
            LocalDate.of(2026, 12, 21),
            List.of("Ship the weekly review"),
            List.of(),
            List.of(),
            List.of(),
            List.of(),
            List.of());

    @Override
    public WeeklyReviewSummary getWeeklyReview() {
      return summary;
    }
  }
}
