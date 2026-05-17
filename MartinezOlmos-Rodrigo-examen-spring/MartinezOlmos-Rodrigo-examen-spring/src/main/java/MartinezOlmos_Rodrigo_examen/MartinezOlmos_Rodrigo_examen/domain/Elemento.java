package MartinezOlmos_Rodrigo_examen.MartinezOlmos_Rodrigo_examen.domain;

public class Elemento {

    private String nombre;
    private boolean esDirectorio;
    private long tamano;
    private String ultimaModificacion;

    public Elemento(String nombre, boolean esDirectorio, long tamano, String ultimaModificacion) {
        this.nombre = nombre;
        this.esDirectorio = esDirectorio;
        this.tamano = tamano;
        this.ultimaModificacion = ultimaModificacion;
    }

    public String getNombre() { return nombre; }
    public boolean isEsDirectorio() { return esDirectorio; }
    public long getTamano() { return tamano; }
    public String getUltimaModificacion() { return ultimaModificacion; }
}