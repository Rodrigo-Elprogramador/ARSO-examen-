import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

@Path("/proxy")
@Produces(MediaType.APPLICATION_JSON)
public class ProxyController {

    private static final String EXCHANGE = "directorio.exchange";
    private static final String ROUTING_KEY = "crear.fichero";
    private static final String SPRING_BASE_URL = "http://localhost:8081/";

    @POST
    @Path("/fichero")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response crearFichero(Map<String, String> body) {
        try {
            ConnectionFactory factory = new ConnectionFactory();
            factory.setHost("localhost");

            ObjectMapper mapper = new ObjectMapper();
            String mensaje = mapper.writeValueAsString(body);

            try (Connection connection = factory.newConnection();
                 Channel channel = connection.createChannel()) {
                channel.exchangeDeclare(EXCHANGE, "direct", true);
                channel.basicPublish(EXCHANGE, ROUTING_KEY, null, mensaje.getBytes());
            }

            return Response.ok(Map.of("mensaje", "Solicitud enviada: " + body.get("nombre"))).build();

        } catch (Exception e) {
            return Response.serverError().entity(Map.of("error", e.getMessage())).build();
        }
    }
    @GET
    @Path("/fichero/{nombre}")
    public Response getInfo(@PathParam("nombre") String nombre) {
        try {
            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(SPRING_BASE_URL)
                    .addConverterFactory(JacksonConverterFactory.create())
                    .build();

            DirectorioClient client = retrofit.create(DirectorioClient.class);
            Map<String, Object> info = client.getInfo(nombre).execute().body();

            return Response.ok(info).build();

        } catch (Exception e) {
            return Response.serverError().entity(Map.of("error", e.getMessage())).build();
        }
    }
}