package cat.tecnocampus.AwayMissionTest.api;


import cat.tecnocampus.AwayMissionTest.application.dto.UnidadDTO;
import cat.tecnocampus.AwayMissionTest.application.dto.UnitTypeDTO;
import cat.tecnocampus.AwayMissionTest.application.service.UnitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/units")
public class UnitRestController {
    private final UnitService unitService;
    public UnitRestController(UnitService unitService) {
        this.unitService = unitService;
    }

    @GetMapping("/{unitName}")
        public UnitTypeDTO getUnitById(@PathVariable String unitName) {

            return unitService.getUnitByName(unitName);
        }

    @PutMapping("/{unitName}/trigger/{triggerId}")
    public void assignTriggerToUnit(@PathVariable String unitName, @PathVariable Long triggerId) {
        unitService.addTriggerToUnit(unitName, triggerId);
    }

    @PutMapping("/{unitName}/habilidad/{habilityId}")
    public void assignHabilityToUnit(@PathVariable String unitName, @PathVariable Long habilityId) {
        unitService.addHabilityToUnit(unitName, habilityId);
    }

    /*@GetMapping()
    public Iterable<UnitDTO> getAllUnits() {
        return unitService.getAllUnits();
    }*/

    @PostMapping("/create/{unitTypeName}/{x}/{y}/{user}")
    public void createUnit(@PathVariable String unitTypeName, @PathVariable int x, @PathVariable int y, @PathVariable int user) {
        unitService.createUnit(unitTypeName, x, y, user);
    }

    @GetMapping()
    public List<UnidadDTO> getAllUnits() {
        return unitService.getAllUnits();
    }
}
