package cat.tecnocampus.AwayMissionTest;

import cat.tecnocampus.AwayMissionTest.domain.Map;
import cat.tecnocampus.AwayMissionTest.domain.Unidad;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;
import cat.tecnocampus.AwayMissionTest.application.dto.UnidadDTO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class AwayTestMission {

	public static void main(String[] args) {

		SpringApplication.run(AwayTestMission.class, args);

		final RestTemplate restTemplate = new RestTemplate();
		final String baseUrl = "http://localhost:8080/api";
		
		UnidadDTO[] arr = restTemplate.getForObject(baseUrl + "/units", UnidadDTO[].class);
		List<UnidadDTO> unidades = arr == null ? List.of() : Arrays.asList(arr);

		Map map=new Map(unidades);
		map.updateMap();

	}



}
