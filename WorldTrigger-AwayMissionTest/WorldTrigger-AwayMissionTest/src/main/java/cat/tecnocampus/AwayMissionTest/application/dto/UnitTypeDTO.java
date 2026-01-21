package cat.tecnocampus.AwayMissionTest.application.dto;

import cat.tecnocampus.AwayMissionTest.domain.Habilidad;
import cat.tecnocampus.AwayMissionTest.domain.Trigger;

import java.util.List;

public record UnitTypeDTO(String name, int movilidad, int trion, int ataque, int defensa, int evasion, int soporte, int tecnica, List<Trigger> triggers, List<Habilidad> habilidades) {
}
