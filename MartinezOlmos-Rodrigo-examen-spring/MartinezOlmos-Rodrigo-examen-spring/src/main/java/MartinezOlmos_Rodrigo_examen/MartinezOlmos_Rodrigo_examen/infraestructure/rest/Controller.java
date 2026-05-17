package MartinezOlmos_Rodrigo_examen.MartinezOlmos_Rodrigo_examen.infraestructure.rest;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/tiempo")
@Tag(name = "Tiempo", description = "API para obtener la fecha actual")
public class Controller {

	@Operation(summary = "Obtener fecha actual", description = "Devuelve la fecha de hoy en formato JSON")
    @GetMapping("/hoy")
    public LocalDate getHoy() {
        return LocalDate.now();
    }

}
