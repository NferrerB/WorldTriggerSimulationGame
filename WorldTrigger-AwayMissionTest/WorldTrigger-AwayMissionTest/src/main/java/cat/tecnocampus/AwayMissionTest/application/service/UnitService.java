package cat.tecnocampus.AwayMissionTest.application.service;


import cat.tecnocampus.AwayMissionTest.application.dto.UnidadDTO;
import cat.tecnocampus.AwayMissionTest.application.dto.UnitTypeDTO;
import cat.tecnocampus.AwayMissionTest.application.mapper.MapperHelper;
import cat.tecnocampus.AwayMissionTest.domain.Unidad;
import cat.tecnocampus.AwayMissionTest.domain.UnitType;
import cat.tecnocampus.AwayMissionTest.repositories.HabilidadesRepository;
import cat.tecnocampus.AwayMissionTest.repositories.TriggerRepository;
import cat.tecnocampus.AwayMissionTest.repositories.UnidadRepository;
import cat.tecnocampus.AwayMissionTest.repositories.UnitTypeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class UnitService {
    private final UnitTypeRepository unitTypeRepository;
    private final TriggerRepository triggerRepository;
    private final HabilidadesRepository habilidadesRepository;
    private final UnidadRepository unidadRepository;


    public UnitService(UnitTypeRepository unitTypeRepository, TriggerRepository triggerRepository, HabilidadesRepository habilidadesRepository, UnidadRepository unidadRepository) {
         List<Unidad> unitsFromDb = unidadRepository.findAll();
        this.unitTypeRepository = unitTypeRepository;
        this.triggerRepository = triggerRepository;
        this.habilidadesRepository = habilidadesRepository;
        this.unidadRepository = unidadRepository;
    }

    public UnitTypeDTO getUnitByName(String unitName){
        UnitType unitType = unitTypeRepository.findByName(unitName);
        if (unitType == null) {
            throw new RuntimeException("Unit type not found: " + unitName);
        }
        return MapperHelper.mapToDTO(unitType);
    }

    public void addTriggerToUnit(String unitName, Long triggerId) {
        UnitType unitType = unitTypeRepository.findByName(unitName);
        if (unitType == null) {
            throw new RuntimeException("Unit type not found: " + unitName);
        }
        unitType.addTrigger(triggerRepository.findById(triggerId).orElseThrow(() -> new RuntimeException("Trigger not found: " + triggerId)));
        unitTypeRepository.save(unitType);

    }

    public void addHabilityToUnit(String unitName, Long habilityId) {
        UnitType unitType = unitTypeRepository.findByName(unitName);
        if (unitType == null) {
            throw new RuntimeException("Unit type not found: " + unitName);
        }
        unitType.addHabilidad(habilidadesRepository.findById(habilityId).orElseThrow(() -> new RuntimeException("Hability not found: " + habilityId)));
        unitTypeRepository.save(unitType);

    }

    public void createUnit(String unitTypeName, int x, int y, int user) {
        UnitType unitType = unitTypeRepository.findByName(unitTypeName);
        List<Unidad> units = unidadRepository.findAll();
        if (unitType == null) {
            throw new RuntimeException("Unit type not found: " + unitTypeName);
        }
        int i=1;
        for(Unidad u : units){
            if(u.getX() == x && u.getY() == y){
                throw new RuntimeException("Position already occupied: (" + x + ", " + y + ")");
            }
            if(u.getCode()/10==user){
                i++;
            }
        }
        int code =user*10 + i;
        Unidad unidad = new Unidad(code,unitType, x, y);
        unidadRepository.save(unidad);
    }

    public List<UnidadDTO> getAllUnits() {
        return this.unidadRepository.findAll().stream().map(MapperHelper::mapToDTO).toList();
    }
}
