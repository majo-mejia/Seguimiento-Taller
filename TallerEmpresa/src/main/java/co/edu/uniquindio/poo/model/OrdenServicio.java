package co.edu.uniquindio.poo.model;

import java.util.ArrayList;

public class OrdenServicio {

    private String numero;
    private Tecnico conductor;
    private Vivienda vivienda;
    private Servicio servicio;
    private ArrayList<Material> listaMateriales;

    public OrdenServicio(String numero, Tecnico conductor,
                         Vivienda vivienda, Servicio servicio) {
        this.numero = numero;
        this.conductor = conductor;
        this.vivienda = vivienda;
        this.servicio = servicio;
        this.listaMateriales = new ArrayList<>();
    }


    public double calcularCostoTotal() {
        return servicio.calcularCosto(0);
    }

    public void agregarMaterial(Material material) {
        listaMateriales.add(material);
    }

    public String getNumero() {
        return numero;
    }

    public Tecnico getConductor() {
        return conductor;
    }

    public Vivienda getVivienda() {
        return vivienda;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public ArrayList<Material> getListaMateriales() {
        return listaMateriales;
    }

    @Override
    public String toString() {
        return "OrdenServicio [numero=" + numero
                + ", tecnico=" + conductor.getNombre()
                + ", vivienda=" + vivienda.getDireccion()
                + ", servicio=" + servicio.getDescripcion()
                + ", costoTotal=$" + calcularCostoTotal() + "]";
    }
}
