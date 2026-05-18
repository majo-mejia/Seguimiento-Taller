package co.edu.uniquindio.poo.model;

public abstract class Servicio {


    protected String id;
    protected String descripcion;
    protected String estado;
    protected double duracionHoras;


    public Servicio(String id, String descripcion, double duracionHoras) {
        this.id = id;
        this.descripcion = descripcion;
        this.duracionHoras = duracionHoras;
        this.estado = "pendiente";
    }

    public abstract double calcularCosto(double tarifaBase);

    public String getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Servicio [id=" + id + ", descripcion=" + descripcion
                + ", estado=" + estado + ", horas=" + duracionHoras + "]";
    }
}
