package cat.tecnocampus.AwayMissionTest.repositories;

import cat.tecnocampus.AwayMissionTest.domain.Trigger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TriggerRepository extends JpaRepository<Trigger, Long> {
}
