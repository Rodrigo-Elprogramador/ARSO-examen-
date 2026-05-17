package MartinezOlmos_Rodrigo_examen.MartinezOlmos_Rodrigo_examen.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;

import MartinezOlmos_Rodrigo_examen.MartinezOlmos_Rodrigo_examen.application.DirectorioService;

import java.util.Map;

@Component
public class FicheroListener {

	@Autowired
	private DirectorioService directorioService;

	@RabbitListener(queues = "directorio.queue")
	public void recibirMensaje(String mensaje) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			Map<String, String> datos = mapper.readValue(mensaje, Map.class);
			directorioService.crearFichero(datos.get("nombre"), datos.get("contenido"));
			System.out.println("Fichero creado desde RabbitMQ: " + datos.get("nombre"));
		} catch (Exception e) {
			System.err.println("Error procesando mensaje: " + e.getMessage());
		}
	}
}