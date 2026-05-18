package co.edu.uniquindio.poo.model;

public class Vivienda {

    private final String direccion;
    private final TipoInmueble tipoInmueble;
    private final int numeroResidentes;

    public Vivienda(String direccion, TipoInmueble tipoInmueble, int numeroResidentes) {
        this.direccion = direccion;
        this.tipoInmueble = tipoInmueble;
        this.numeroResidentes = numeroResidentes;
    }


    public String getDireccion() {
        return direccion;
    }

    public TipoInmueble getTipoInmueble() {
        return tipoInmueble;
    }

    public int getNumeroResidentes() {
        return numeroResidentes;
    }

    @Override
    public String toString() {
        return "Vivienda [direccion=" + direccion
                + ", tipo=" + tipoInmueble
                + ", residentes=" + numeroResidentes + "]";
    }
}