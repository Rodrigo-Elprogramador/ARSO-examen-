import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import java.util.Map;

public interface DirectorioClient {

    @GET("directorio/{nombre}")
    Call<Map<String, Object>> getInfo(@Path("nombre") String nombre);
}