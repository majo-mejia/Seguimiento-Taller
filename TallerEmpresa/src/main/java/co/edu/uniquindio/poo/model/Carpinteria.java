package co.edu.uniquindio.poo.model;

public class Carpinteria extends Servicio {

    private boolean isTrabajoEstructural;
    private boolean herramientaPesada;

    public Carpinteria(String id, String descripcion, double duracionHoras,
                       boolean isTrabajoEstructural, boolean herramientaPesada) {
        super(id, descripcion, duracionHoras);
        this.isTrabajoEstructural = isTrabajoEstructural;
        this.herramientaPesada = herramientaPesada;
    }

    @Override
    public double calcularCosto(double tarifaBase) {
        double costo = 60000;
        if (herramientaPesada) {
            costo = costo + 15000;
        }
        return costo;
    }


    public boolean isTrabajoEstructural() {
        return isTrabajoEstructural;
    }

    public boolean isHerramientaPesada() {
        return herramientaPesada;
    }

    @Override
    public String toString() {
        return "Carpinteria [" + super.toString()
                + ", estructural=" + isTrabajoEstructural
                + ", herramientaPesada=" + herramientaPesada + "]";
    }
}
