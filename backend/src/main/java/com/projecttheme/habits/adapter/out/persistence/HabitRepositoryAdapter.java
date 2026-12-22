package com.projecttheme.habits.adapter.out.persistence;

import com.projecttheme.habits.application.port.out.HabitRepository;
import com.projecttheme.habits.domain.Habit;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class HabitRepositoryAdapter implements HabitRepository {

  private final HabitJpaRepository habitJpaRepository;
  private final HabitCheckInJpaRepository checkInJpaRepository;

  public HabitRepositoryAdapter(
      HabitJpaRepository habitJpaRepository, HabitCheckInJpaRepository checkInJpaRepository) {
    this.habitJpaRepository = habitJpaRepository;
    this.checkInJpaRepository = checkInJpaRepository;
  }

  @Override
  public List<Habit> findAllHabits() {
    return habitJpaRepository.findAll().stream().map(HabitRepositoryAdapter::toDomain).toList();
  }

  @Override
  public Optional<Habit> findHabitById(long id) {
    return habitJpaRepository.findById(id).map(HabitRepositoryAdapter::toDomain);
  }

  @Override
  public Habit addHabit(String name) {
    return toDomain(habitJpaRepository.save(new HabitJpaEntity(name)));
  }

  @Override
  public void toggleCheckIn(long habitId, LocalDate date) {
    Optional<HabitCheckInJpaEntity> existing =
        checkInJpaRepository.findByHabitIdAndCheckDate(habitId, date);
    if (existing.isPresent()) {
      checkInJpaRepository.delete(existing.get());
    } else {
      checkInJpaRepository.save(new HabitCheckInJpaEntity(habitId, date));
    }
  }

  @Override
  public List<LocalDate> findCheckedDates(long habitId, LocalDate start, LocalDate end) {
    return checkInJpaRepository.findByHabitIdAndCheckDateBetween(habitId, start, end).stream()
        .map(HabitCheckInJpaEntity::getCheckDate)
        .toList();
  }

  private static Habit toDomain(HabitJpaEntity entity) {
    return new Habit(entity.getId(), entity.getName());
  }
}
