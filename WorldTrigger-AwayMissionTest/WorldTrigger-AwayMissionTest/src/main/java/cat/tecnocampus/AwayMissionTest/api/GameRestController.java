package cat.tecnocampus.AwayMissionTest.api;


import cat.tecnocampus.AwayMissionTest.application.service.MapService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class GameRestController {
    private final MapService mapService;
    public GameRestController(MapService mapService) {
        this.mapService = mapService;
    }

    @GetMapping("/updateMap")
    public void updateMap() {
        mapService.updateMap();
    }



}
