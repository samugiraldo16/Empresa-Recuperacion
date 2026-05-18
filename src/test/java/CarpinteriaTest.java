import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarpinteriaTest {


    @Test
    public void testCalcularCostoCarpinteria(){
        Carpinteria carpinteria = new Carpinteria("A1",
                "Cocina", "Pendiente", 4,
                true, true);

        double costo = carpinteria.calcularCosto();

        assertEquals(75000, costo);
    }


}