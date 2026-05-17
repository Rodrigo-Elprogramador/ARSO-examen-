package MartinezOlmos_Rodrigo_examen.MartinezOlmos_Rodrigo_examen.infraestructure.dto;

import jakarta.validation.constraints.NotBlank;

public class FicheroDTO {
    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;
    @NotBlank(message = "El contenido no puede estar vacío")
    private String contenido;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }
}