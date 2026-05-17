import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Path("/textos")
@Produces(MediaType.APPLICATION_JSON)
public class TextosResource {

    private static Map<Integer, String> textos = new HashMap<>();
    private static Map<Integer, LocalDate> fechas = new HashMap<>();

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public void putTexto(@PathParam("id") int id, Map<String, String> body) {
        textos.put(id, body.get("texto"));
        fechas.put(id, LocalDate.now());
    }

    @GET
    @Path("/{id}")
    public Map<String, Object> getTexto(@PathParam("id") int id) {
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("actualizado", fechas.get(id).toString());
        respuesta.put("texto", textos.get(id));
        return respuesta;
    }
}