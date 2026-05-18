import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FontaneriaTest {
    @Test
    public void testCalcularCostoFontaneria(){
        Fontaneria fontaneria = new Fontaneria("F1",
                "Cambio tuberia", "Pendiente",
                3, true, TipoMaterial.PVC);

        double costo = fontaneria.calcularCosto();
        assertEquals(50000, costo);
    }


}