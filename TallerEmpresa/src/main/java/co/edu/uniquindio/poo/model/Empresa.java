package co.edu.uniquindio.poo.model;

import java.util.ArrayList;


public class Empresa {

    private String nit;
    private String nombre;


    private ArrayList<Servicio> listServicios;
    private ArrayList<OrdenServicio> listOrdenesServicio;
    private ArrayList<Vivienda> listViviendas;
    private ArrayList<Tecnico> listTecnicos;
    private ArrayList<Material> listMateriales;


    public Empresa(String nit, String nombre) {
        this.nit = nit;
        this.nombre = nombre;
        this.listServicios = new ArrayList<>();
        this.listOrdenesServicio = new ArrayList<>();
        this.listViviendas = new ArrayList<>();
        this.listTecnicos = new ArrayList<>();
        this.listMateriales = new ArrayList<>();
    }


    public double calcularCostoTotalServicio(String idServicio) {

        for (int i = 0; i < listOrdenesServicio.size(); i++) {
            OrdenServicio orden = listOrdenesServicio.get(i);
            if (orden.getServicio().getId().equals(idServicio)) {
                return orden.calcularCostoTotal();
            }
        }
        System.out.println("No se encontró el servicio con ID: " + idServicio);
        return 0;
    }


    public boolean registrarTecnico(Tecnico tecnico) {

        for (int i = 0; i < listTecnicos.size(); i++) {
            Tecnico t = listTecnicos.get(i);

            if (t.getIdentificacion().equals(tecnico.getIdentificacion())) {
                System.out.println("ERROR: Ya existe un técnico con la identificación: "
                        + tecnico.getIdentificacion());
                return false;
            }
        }

        listTecnicos.add(tecnico);
        System.out.println("Técnico registrado exitosamente: " + tecnico.getNombre());
        return true;
    }


    public ArrayList<Servicio> obtenerServiciosDeVivienda(String direccion) {

        ArrayList<Servicio> serviciosEncontrados = new ArrayList<>();

        for (int i = 0; i < listOrdenesServicio.size(); i++) {
            OrdenServicio orden = listOrdenesServicio.get(i);

            if (orden.getVivienda().getDireccion().equals(direccion)) {
                serviciosEncontrados.add(orden.getServicio());
            }
        }

        if (serviciosEncontrados.isEmpty()) {
            System.out.println("No hay servicios registrados para la vivienda: " + direccion);
        }

        return serviciosEncontrados;
    }


    public boolean actualizarEstadoServicio(String idServicio, String nuevoEstado) {

        for (int i = 0; i < listServicios.size(); i++) {
            Servicio s = listServicios.get(i);
            if (s.getId().equals(idServicio)) {
                s.setEstado(nuevoEstado);
                System.out.println("Estado actualizado: servicio " + idServicio
                        + " ahora está en: " + nuevoEstado);
                return true;
            }
        }
        System.out.println("No se encontró el servicio con ID: " + idServicio);
        return false;
    }


    public double calcularCostoTotalVivienda(String direccion) {
        double costoTotal = 0;

        for (int i = 0; i < listOrdenesServicio.size(); i++) {
            OrdenServicio orden = listOrdenesServicio.get(i);
            if (orden.getVivienda().getDireccion().equals(direccion)) {
                costoTotal = costoTotal + orden.calcularCostoTotal();
            }
        }

        System.out.println("Costo total para la vivienda " + direccion + ": $" + costoTotal);
        return costoTotal;
    }


    public void agregarServicio(Servicio servicio) {
        listServicios.add(servicio);
    }

    public void agregarOrdenServicio(OrdenServicio orden) {
        listOrdenesServicio.add(orden);
    }

    public void agregarVivienda(Vivienda vivienda) {
        listViviendas.add(vivienda);
    }

    public void agregarMaterial(Material material) {
        listMateriales.add(material);
    }


    public String getNit() { return nit; }
    public String getNombre() { return nombre; }
    public ArrayList<Servicio> getListServicios() { return listServicios; }
    public ArrayList<OrdenServicio> getListOrdenesServicio() { return listOrdenesServicio; }
    public ArrayList<Vivienda> getListViviendas() { return listViviendas; }
    public ArrayList<Tecnico> getListTecnicos() { return listTecnicos; }
    public ArrayList<Material> getListMateriales() { return listMateriales; }

    @Override
    public String toString() {
        return "Empresa [nit=" + nit + ", nombre=" + nombre
                + ", tecnicos=" + listTecnicos.size()
                + ", ordenes=" + listOrdenesServicio.size() + "]";
    }
}
