package MartinezOlmos_Rodrigo_examen.MartinezOlmos_Rodrigo_examen.infraestructure.rest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import MartinezOlmos_Rodrigo_examen.MartinezOlmos_Rodrigo_examen.application.DirectorioService;
import MartinezOlmos_Rodrigo_examen.MartinezOlmos_Rodrigo_examen.infraestructure.dto.FicheroDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

// curl correctos:
// curl -X POST http://localhost:8081/directorio/fichero -H "Content-Type: application/json" -d "{\"nombre\":\"test.txt\",\"contenido\":\"hola\"}"
// curl http://localhost:8081/directorio
// curl http://localhost:8081/directorio/test.txt

// curl errores:
// curl http://localhost:8081/directorio/noexiste.txt  -> 404
// curl -X POST http://localhost:8081/directorio/fichero -H "Content-Type: application/json" -d "{\"nombre\":\"\",\"contenido\":\"hola\"}"  -> 400

@RestController
@RequestMapping("/directorio")
@Tag(name = "Directorio", description = "Gestión de directorio del sistema de ficheros")
public class DirectorioController {

    @Autowired
    private DirectorioService directorioService;

    @PostMapping("/fichero")
    @Operation(summary = "Crear un fichero")
    public EntityModel<Map<String, String>> crearFichero(@Valid @RequestBody FicheroDTO dto) throws IOException {
        directorioService.crearFichero(dto.getNombre(), dto.getContenido());
        Map<String, String> resp = Map.of("mensaje", "Fichero creado: " + dto.getNombre());
        return EntityModel.of(resp,
                WebMvcLinkBuilder.linkTo(DirectorioController.class).slash("fichero").withSelfRel(),
                WebMvcLinkBuilder.linkTo(DirectorioController.class).withRel("directorio"));
    }

    @GetMapping
    @Operation(summary = "Listar directorio")
    public CollectionModel<EntityModel<String>> listar() throws IOException {
        List<String> nombres = directorioService.listar();
        List<EntityModel<String>> lista = new ArrayList<>();
        for (String nombre : nombres) {
            lista.add(EntityModel.of(nombre,
                    WebMvcLinkBuilder.linkTo(DirectorioController.class).slash(nombre).withSelfRel()));
        }
        return CollectionModel.of(lista,
                WebMvcLinkBuilder.linkTo(DirectorioController.class).withSelfRel());
    }

    @GetMapping("/{nombre}")
    @Operation(summary = "Info de un elemento")
    public EntityModel<Map<String, Object>> getInfo(@PathVariable String nombre) throws IOException {
        Map<String, Object> info = directorioService.getInfo(nombre);
        return EntityModel.of(info,
                WebMvcLinkBuilder.linkTo(DirectorioController.class).slash(nombre).withSelfRel(),
                WebMvcLinkBuilder.linkTo(DirectorioController.class).withRel("directorio"));
    }
}
