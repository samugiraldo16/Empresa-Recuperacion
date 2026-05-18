import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class EmpresaTest {

    @Test
    public void testRegistrarTecnico(){
        Empresa empresa = new Empresa("123", "Uniquindio");

        Tecnico tecnico = new Tecnico("Samuel",
                "1092457996", "Electricista", 5);

        boolean resultado = empresa.registrarTecnico(tecnico);

        assertTrue(resultado);
    }

    @Test
    public void testNoRegistrartecnicoDuplicado(){
        Empresa empresa = new Empresa("123", "Uniquindio");

        Tecnico tecnico1 = new Tecnico("Samuel",
                "1092457996", "Electricista", 5);

        Tecnico tecnico2 = new Tecnico("Juan", "1092457882",
                "Pendejo", 2);

        empresa.registrarTecnico(tecnico1);

        boolean resultado = empresa.registrarTecnico(tecnico2);

        assertTrue(resultado);
    }

    @Test
    public void testObtenerServicioPorVivienda() {
        Empresa empresa = new Empresa("123", "Uniquindio");

        Vivienda vivienda = new Vivienda("Calle 10",
                4, TipoInmueble.CASA);

        Tecnico tecnico = new Tecnico("Pedro", "222",
                "Electricista", 3);

        Electricidad servicio = new Electricidad("E1",
                "Instalacion", "Pendiente", 2, 2, false);

        OrdenServicio orden = new OrdenServicio("01", servicio, tecnico, vivienda);

        empresa.agregarOrdenServicio(orden);

        ArrayList<Servicio> servicios = empresa.obtenerServiciosPorVivienda("Calle 10");

        assertEquals(1, servicios.size());
    }

    @Test
    public void testActualizarEstadoServicio(){
        Empresa empresa = new Empresa("123", "Uniquindio");

        Electricidad servicio = new Electricidad("E1", "Cableado",
                "Pendiente", 3, 5, false);

        empresa.agregarServicio(servicio);

        boolean actualizado = empresa.actualizarEstadoServicio("E1", "Completado");

        assertTrue(actualizado);

        assertEquals("Completado", servicio.getEstado());
    }

    @Test
    public void testCalcularCostoTotalVivienda(){
        Empresa empresa = new Empresa("123", "Uniquindio");

        Vivienda vivienda = new Vivienda("Carrera 15", 3, TipoInmueble.APARTAMENTO);

        Tecnico tecnico = new Tecnico("Luis", "333", "Tecnico", 4);

        Electricidad electricidad = new Electricidad("E1", "Luces", "Pendiente",
                2, 3, true);

        Carpinteria carpinteria = new Carpinteria("C1", "Closet", "Pendiente",
                5, false, true);

        OrdenServicio orden1 = new OrdenServicio("01", electricidad, tecnico, vivienda);

        OrdenServicio orden2 = new OrdenServicio("02", carpinteria, tecnico, vivienda);

        empresa.agregarOrdenServicio(orden1);
        empresa.agregarOrdenServicio(orden2);

        double total = empresa.calcularCostoTotalVivienda("Carrera 15");

        assertEquals(145000, total);
    }
}