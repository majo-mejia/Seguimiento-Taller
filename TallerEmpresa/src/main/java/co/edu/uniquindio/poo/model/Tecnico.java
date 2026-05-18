package co.edu.uniquindio.poo.model;

public class Tecnico {

    private final String nombre;
    private final String identificacion;
    private final String certificacion;
    private final int aniosExperiencia;

    public Tecnico(String nombre, String identificacion,
                   String certificacion, int aniosExperiencia) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.certificacion = certificacion;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getNombre() {
        return nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getCertificacion() {
        return certificacion;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    @Override
    public String toString() {
        return "Tecnico [nombre=" + nombre
                + ", id=" + identificacion
                + ", certificacion=" + certificacion
                + ", experiencia=" + aniosExperiencia + " años]";
    }
}

