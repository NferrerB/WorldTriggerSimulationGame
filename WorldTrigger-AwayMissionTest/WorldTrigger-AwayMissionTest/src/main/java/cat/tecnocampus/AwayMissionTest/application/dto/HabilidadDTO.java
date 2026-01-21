package cat.tecnocampus.AwayMissionTest.application.dto;

import cat.tecnocampus.AwayMissionTest.domain.UnitType;

import java.util.List;

public record HabilidadDTO(Long id, String name, String description, List<UnitType> users) {
}
