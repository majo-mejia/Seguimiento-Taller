package co.edu.uniquindio.poo.model;

public class Electricidad extends Servicio {

    private int cantCircuitos;
    private boolean trabajoAlturas;


    public Electricidad(String id, String descripcion, double duracionHoras,
                        int cantCircuitos, boolean trabajoAlturas) {
        super(id, descripcion, duracionHoras);
        this.cantCircuitos = cantCircuitos;
        this.trabajoAlturas = trabajoAlturas;
    }


    @Override
    public double calcularCosto(double tarifaBase) {
        double costo = 50000; // Tarifa base
        if (trabajoAlturas) {
            costo = costo + 20000; // Cargo adicional por altura
        }
        return costo;
    }


    public int getCantCircuitos() {
        return cantCircuitos;
    }

    public boolean isTrabajoAlturas() {
        return trabajoAlturas;
    }

    @Override
    public String toString() {
        return "Electricidad [" + super.toString()
                + ", circuitos=" + cantCircuitos
                + ", alturas=" + trabajoAlturas + "]";
    }
}

