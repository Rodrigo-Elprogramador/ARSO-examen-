package MartinezOlmos_Rodrigo_examen.MartinezOlmos_Rodrigo_examen.application;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.*;

@Service
public class DirectorioService {

    @Value("${directorio.ruta}")
    private String ruta;

    // Crear fichero
    public void crearFichero(String nombre, String contenido) throws IOException {
        Path dir = Paths.get(ruta);
        if (!Files.exists(dir)) {
            Files.createDirectories(dir);
        }
        Path fichero = dir.resolve(nombre);
        Files.writeString(fichero, contenido);
    }

    // Listar directorio
    public List<String> listar() throws IOException {
        Path dir = Paths.get(ruta);
        List<String> lista = new ArrayList<>();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path entry : stream) {
                lista.add(entry.getFileName().toString());
            }
        }
        return lista;
    }

    // Info de un elemento
    public Map<String, Object> getInfo(String nombre) throws IOException {
        Path path = Paths.get(ruta).resolve(nombre);
        BasicFileAttributes attrs = Files.readAttributes(path, BasicFileAttributes.class);
        Map<String, Object> info = new HashMap<>();
        info.put("nombre", nombre);
        info.put("esDirectorio", attrs.isDirectory());
        info.put("tamano", attrs.size());
        info.put("ultimaModificacion", attrs.lastModifiedTime().toString());
        return info;
    }
}