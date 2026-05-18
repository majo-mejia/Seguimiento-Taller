package co.edu.uniquindio.poo.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class EmpresaTest {

    private Empresa empresa;
    private Tecnico tecnico1;
    private Tecnico tecnico2;
    private Vivienda vivienda1;
    private Vivienda vivienda2;
    private Electricidad servElec;
    private Fontaneria servFont;
    private Carpinteria servCarp;
    private OrdenServicio orden1;
    private OrdenServicio orden2;
    private OrdenServicio orden3;

    @BeforeEach
    public void setUp() {
        // Creamos la empresa
        empresa = new Empresa("900123456-7", "UniquindioMantenimientoSAS");

        // Creamos técnicos
        tecnico1 = new Tecnico("Carlos Perez", "1050123456", "RETIE", 5);
        tecnico2 = new Tecnico("Ana Gomez", "1023456789", "SENA Fontanería", 3);

        // Creamos viviendas
        vivienda1 = new Vivienda("Calle 10 #5-20", TipoInmueble.CASA, 4);
        vivienda2 = new Vivienda("Carrera 8 #12-35", TipoInmueble.APARTAMENTO, 2);

        // Creamos servicios
        servElec = new Electricidad("E001", "Revisión eléctrica", 3.0, 5, true);
        servFont = new Fontaneria("F001", "Reparación tubería", 2.5,
                true, Fontaneria.TipoMaterial.PVC);
        servCarp = new Carpinteria("C001", "Instalación puerta", 4.0, true, true);

        // Agregamos servicios a la empresa
        empresa.agregarServicio(servElec);
        empresa.agregarServicio(servFont);
        empresa.agregarServicio(servCarp);

        // Registramos técnicos
        empresa.registrarTecnico(tecnico1);
        empresa.registrarTecnico(tecnico2);

        // Registramos viviendas
        empresa.agregarVivienda(vivienda1);
        empresa.agregarVivienda(vivienda2);

        // Creamos órdenes de servicio
        orden1 = new OrdenServicio("ORD-001", tecnico1, vivienda1, servElec);
        orden2 = new OrdenServicio("ORD-002", tecnico2, vivienda1, servFont);
        orden3 = new OrdenServicio("ORD-003", tecnico1, vivienda2, servCarp);

        empresa.agregarOrdenServicio(orden1);
        empresa.agregarOrdenServicio(orden2);
        empresa.agregarOrdenServicio(orden3);
    }


    @Test
    public void testCalcularCostoElectricidadConAlturas() {
        double costoEsperado = 70000.0;
        double costoReal = empresa.calcularCostoTotalServicio("E001");
        assertEquals(costoEsperado, costoReal,
                "El costo de electricidad con alturas debe ser $70.000");
    }


    @Test
    public void testCalcularCostoElectricidadSinAlturas() {

        Electricidad servSinAlturas = new Electricidad("E002", "Tomas corriente", 1.0, 2, false);
        empresa.agregarServicio(servSinAlturas);
        OrdenServicio ordenExtra = new OrdenServicio("ORD-004", tecnico1, vivienda2, servSinAlturas);
        empresa.agregarOrdenServicio(ordenExtra);

        double costoReal = empresa.calcularCostoTotalServicio("E002");
        assertEquals(50000.0, costoReal,
                "El costo de electricidad sin alturas debe ser $50.000");
    }


    @Test
    public void testCalcularCostoFontaneriaConCorteAgua() {
        double costoReal = empresa.calcularCostoTotalServicio("F001");
        assertEquals(50000.0, costoReal,
                "El costo de fontanería con corte de agua debe ser $50.000");
    }

    @Test
    public void testCalcularCostoCarpinteriaConHerramientaPesada() {
        double costoReal = empresa.calcularCostoTotalServicio("C001");
        assertEquals(75000.0, costoReal,
                "El costo de carpintería con herramienta pesada debe ser $75.000");
    }


    @Test
    public void testRegistrarTecnicoExitoso() {
        int cantidadAntes = empresa.getListTecnicos().size();
        Tecnico nuevoTecnico = new Tecnico("Maria Lopez", "999", "Plomería", 2);

        boolean resultado = empresa.registrarTecnico(nuevoTecnico);

        assertTrue(resultado, "El registro debe retornar true cuando es exitoso");
        assertEquals(cantidadAntes + 1, empresa.getListTecnicos().size(),
                "Debe haber un técnico más en la lista");
    }

    @Test
    public void testRegistrarTecnicoDuplicado() {
        int cantidadAntes = empresa.getListTecnicos().size();
        Tecnico duplicado = new Tecnico("Carlos Falso", "1056", "Ninguna", 0);

        boolean resultado = empresa.registrarTecnico(duplicado);

        assertFalse(resultado, "Registrar duplicado debe retornar false");
        assertEquals(cantidadAntes, empresa.getListTecnicos().size(),
                "No debe aumentar la cantidad de técnicos al registrar duplicado");
    }


    @Test
    public void testObtenerServiciosDeViviendaConResultados() {

        ArrayList<Servicio> servicios = empresa.obtenerServiciosDeVivienda("Calle 10 #5-20");

        assertEquals(2, servicios.size(),
                "La vivienda Calle 10 debe tener 2 servicios programados");
    }


    @Test
    public void testObtenerServiciosDeViviendaSinResultados() {

        ArrayList<Servicio> servicios = empresa.obtenerServiciosDeVivienda("Dirección Falsa #0-0");

        assertTrue(servicios.isEmpty(),
                "Una dirección que no existe debe retornar lista vacía");
    }


    @Test
    public void testActualizarEstadoServicioExitoso() {

        assertEquals("pendiente", servElec.getEstado());

        boolean resultado = empresa.actualizarEstadoServicio("E001", "en progreso");

        assertTrue(resultado, "Actualizar estado debe retornar true cuando el servicio existe");
        assertEquals("en progreso", servElec.getEstado(),
                "El estado debe haberse actualizado a 'en progreso'");
    }


    @Test
    public void testActualizarEstadoServicioNoExiste() {
        boolean resultado = empresa.actualizarEstadoServicio("X999", "completado");

        assertFalse(resultado,
                "Actualizar estado de servicio inexistente debe retornar false");
    }


    @Test
    public void testCalcularCostoTotalVivienda() {
        double costoReal = empresa.calcularCostoTotalVivienda("Calle 10 #5-20");
        assertEquals(120000.0, costoReal,
                "El costo total de vivienda1 debe ser $120.000 (70000 + 50000)");
    }


    @Test
    public void testCalcularCostoTotalViviendaSinServicios() {

        Vivienda viviendaSola = new Vivienda("Calle 99 #1-1", TipoInmueble.CASA, 1);
        empresa.agregarVivienda(viviendaSola);

        double costoReal = empresa.calcularCostoTotalVivienda("Calle 99 #1-1");
        assertEquals(0.0, costoReal,
                "Una vivienda sin servicios programados debe tener costo total $0");
    }


}
