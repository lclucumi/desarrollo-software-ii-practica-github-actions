import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

// Las expectativas que fallaban en la demostracion ya fueron corregidas.
// El nombre de la clase se conserva para reconocer el ejercicio anterior.
// La regla real es 2000 por kilometro y recargo prioritario del 25 %.
class DemostracionPruebasFallidasTest {
    @Test
    void falloIntencionalCincoKmConPrioridad() {
        DeliveryCostCalculator calculador = new DeliveryCostCalculator();
        double resultado = calculador.calculate(5.0, true);
        // Valor correcto para cinco kilometros con prioridad: 12500.
        assertEquals(12500.0, resultado, 0.001);
    }

    @Test
    void falloIntencionalCincoKmSinPrioridad() {
        DeliveryCostCalculator calculador = new DeliveryCostCalculator();
        double resultado = calculador.calculate(5.0, false);
        // Valor correcto para cinco kilometros sin prioridad: 10000.
        assertEquals(10000.0, resultado, 0.001);
    }
}
