package cat.tecnocampus.AwayMissionTest.application.mapper;

import cat.tecnocampus.AwayMissionTest.application.dto.HabilidadDTO;
import cat.tecnocampus.AwayMissionTest.application.dto.TriggerDTO;
import cat.tecnocampus.AwayMissionTest.application.dto.UnidadDTO;
import cat.tecnocampus.AwayMissionTest.application.dto.UnitTypeDTO;
import cat.tecnocampus.AwayMissionTest.domain.Habilidad;
import cat.tecnocampus.AwayMissionTest.domain.Trigger;
import cat.tecnocampus.AwayMissionTest.domain.Unidad;
import cat.tecnocampus.AwayMissionTest.domain.UnitType;

public class MapperHelper {

    public static UnitTypeDTO mapToDTO(UnitType unitType) {

        return new UnitTypeDTO(unitType.getName(), unitType.getMovilidad(), unitType.getTrion(),
                unitType.getAtaque(), unitType.getDefensa(), unitType.getEvasion(),
                unitType.getSoporte(), unitType.getTecnica(), unitType.getTriggers(),unitType.getHabilidad() );
    }

    public static TriggerDTO mapToDTO(Trigger trigger) {
        return new TriggerDTO(trigger.getId(), trigger.getName(), trigger.getDescription(),trigger.getUsers() );
    }

    public static HabilidadDTO mapToDTO(Habilidad habilidad) {
        return new HabilidadDTO(habilidad.getId(), habilidad.getName(), habilidad.getDescription(),habilidad.getUsers() );
    }

    public static UnidadDTO mapToDTO(Unidad unit) {
        return new UnidadDTO(unit.getCode(), mapToDTO(unit.getType()), unit.getX(), unit.getY());
    }
}
