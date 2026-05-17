package MartinezOlmos_Rodrigo_examen.MartinezOlmos_Rodrigo_examen.infraestructure.dto;

public class ElementoDTO {
    private String nombre;
    private boolean esDirectorio;
    private long tamano;
    private String ultimaModificacion;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public boolean isEsDirectorio() { return esDirectorio; }
    public void setEsDirectorio(boolean esDirectorio) { this.esDirectorio = esDirectorio; }
    public long getTamano() { return tamano; }
    public void setTamano(long tamano) { this.tamano = tamano; }
    public String getUltimaModificacion() { return ultimaModificacion; }
    public void setUltimaModificacion(String ultimaModificacion) { this.ultimaModificacion = ultimaModificacion; }
}