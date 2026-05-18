package co.edu.uniquindio.poo.model;

public class Fontaneria extends Servicio {

    public enum TipoMaterial {
        PVC,
        COBRE
    }

    private boolean corteAgua;
    private TipoMaterial tipoMaterial;

    public Fontaneria(String id, String descripcion, double duracionHoras,
                      boolean corteAgua, TipoMaterial tipoMaterial) {
        super(id, descripcion, duracionHoras);
        this.corteAgua = corteAgua;
        this.tipoMaterial = tipoMaterial;
    }

    @Override
    public double calcularCosto(double tarifaBase) {
        double costo = 40000;
        if (corteAgua) {
            costo = costo + 10000;
        }
        return costo;
    }


    public boolean isCorteAgua() {
        return corteAgua;
    }

    public TipoMaterial getTipoMaterial() {
        return tipoMaterial;
    }

    @Override
    public String toString() {
        return "Fontaneria [" + super.toString()
                + ", corteAgua=" + corteAgua
                + ", material=" + tipoMaterial + "]";
    }
}
