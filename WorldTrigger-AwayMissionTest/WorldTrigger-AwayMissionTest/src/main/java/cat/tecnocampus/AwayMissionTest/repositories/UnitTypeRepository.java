package cat.tecnocampus.AwayMissionTest.repositories;

import cat.tecnocampus.AwayMissionTest.domain.UnitType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UnitTypeRepository extends JpaRepository<UnitType, Long> {

    @Query("""
            SELECT u FROM UnitType u WHERE u.name = :name
    """)
    UnitType findByName(String name);
}



