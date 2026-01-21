package cat.tecnocampus.AwayMissionTest.application.dto;

import cat.tecnocampus.AwayMissionTest.domain.UnitType;

import java.util.List;
import java.util.Set;

public record TriggerDTO (Long id, String name, String description, List<UnitType> users) {
}
