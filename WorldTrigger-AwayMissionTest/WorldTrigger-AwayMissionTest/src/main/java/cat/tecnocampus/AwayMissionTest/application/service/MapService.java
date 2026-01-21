// java
package cat.tecnocampus.AwayMissionTest.application.service;

import cat.tecnocampus.AwayMissionTest.domain.Map;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.awt.GraphicsEnvironment;

@Service
@Transactional
public class MapService {

    private static final Logger logger = LoggerFactory.getLogger(MapService.class);

    public MapService() {
    }

    public void updateMap(){
       Map.updateMap();
    }
}
