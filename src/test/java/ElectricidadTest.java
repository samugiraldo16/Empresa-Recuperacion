import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ElectricidadTest {
    @Test
    public void testCalcularCostoElectricidad(){
        Electricidad electricidad = new Electricidad(
                "E1", "Reparacion electrica",
                "Pendiente", 2, 3,
                true);

        double costo = electricidad.calcularCosto();

        assertEquals(70000, costo);
    }


}