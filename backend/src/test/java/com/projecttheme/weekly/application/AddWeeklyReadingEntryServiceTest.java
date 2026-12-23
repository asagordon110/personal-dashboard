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

class AddWeeklyReadingEntryServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-22T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void addsAReadingEntryForTheCurrentWeekAndReturnsTheUpdatedSummary() {
    FakeWeeklyReviewRepository repository = new FakeWeeklyReviewRepository();
    FakeGetWeeklyReview getWeeklyReview = new FakeGetWeeklyReview();
    AddWeeklyReadingEntryService service =
        new AddWeeklyReadingEntryService(repository, getWeeklyReview, FIXED_CLOCK);

    WeeklyReviewSummary result = service.addWeeklyReadingEntry("Atomic Habits, ch. 3");

    assertThat(repository.savedWeekStart).isEqualTo(LocalDate.of(2026, 12, 21));
    assertThat(repository.savedPanel).isEqualTo(WeeklyNotePanel.READING);
    assertThat(repository.savedText).isEqualTo("Atomic Habits, ch. 3");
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
            List.of(),
            List.of("Atomic Habits, ch. 3"),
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
