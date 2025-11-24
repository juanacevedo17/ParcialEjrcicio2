import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class TestInterestCalculator {

    private InterestCalculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new InterestCalculator();
    }

    // PRUEBAS PARA calculateCompound()

    @Test
    public void testCalculateCompoundConValoresSimples() {
        double resultado = calculator.calculateCompound(1000, 0.1, 1);
        assertEquals(1100, resultado, 0.001, "1000 con 10% de interés por 1 año debe ser 110");
    }

    @Test
    public void testCalculateCompoundConCeroAnios() {
        double resultado = calculator.calculateCompound(1000, 0.1, 0);
        assertEquals(1000, resultado, 0.001, "Con 0 años debe retornar el principal");
    }

    @Test
    public void testCalculateCompoundConTasaCero() {
        double resultado = calculator.calculateCompound(1000, 0, 5);
        assertEquals(1000, resultado, 0.001, "Con tasa 0% debe retornar el principal");
    }

    @Test
    public void testCalculateCompoundConValoresGrandes() {
        double resultado = calculator.calculateCompound(10000, 0.15, 10);
        double esperado = 10000 * Math.pow(1.15, 10);
        assertEquals(esperado, resultado, 0.001, "Debe calcular correctamente con valores grandes");
    }

    @Test
    public void testCalculateCompoundConPrincipalNegativoLanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompound(-1000, 0.1, 5);
        });
        assertEquals("Principal must be positive", exception.getMessage());
    }

    @Test
    public void testCalculateCompoundConTasaNegativaLanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompound(1000, -0.1, 5);
        });
        assertEquals("Rate must be positive", exception.getMessage());
    }

    @Test
    public void testCalculateCompoundConAniosNegativosLanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompound(1000, 0.1, -5);
        });
        assertEquals("Years must be positive", exception.getMessage());
    }

    // PRUEBAS PARA monthlyPayment()

    @Test
    public void testMonthlyPaymentConValoresTipicos() {
        // Préstamo: $10000, 5% anual, 12 meses
        double resultado = calculator.monthlyPayment(10000, 0.05, 12);
        double esperado = 856.07; // Valor calculado externamente
        assertEquals(esperado, resultado, 0.01, "El pago mensual debe ser aproximadamente 856.07");
    }

    @Test
    public void testMonthlyPaymentConPlazoMasLargoProduceCuotaMenor() {
        double pago12Meses = calculator.monthlyPayment(10000, 0.05, 12);
        double pago24Meses = calculator.monthlyPayment(10000, 0.05, 24);
        
        assertTrue(pago24Meses < pago12Meses, 
            "Un préstamo a más meses debe tener una cuota mensual menor");
        
        // Verificación adicional: la cuota de 24 meses debe ser aproximadamente la mitad de la de 12 meses
        assertEquals(pago12Meses / 2, pago24Meses, pago12Meses * 0.3, 
            "La cuota de 24 meses debe ser significativamente menor que la de 12 meses");
    }



    @Test
    public void testMonthlyPaymentConTasaCero() {
    double resultado = calculator.monthlyPayment(12000, 0, 12);
    double esperado = 1000; // 12000 / 12 = 1000
    assertEquals(esperado, resultado, 0.001, "Con tasa 0% el pago debe ser principal/meses");
    }

    @Test
    public void testMonthlyPaymentConPrincipalCeroLanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(0, 0.05, 12);
        });
        assertEquals("Invalid values", exception.getMessage());
    }

    @Test
    public void testMonthlyPaymentConPrincipalNegativoLanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(-10000, 0.05, 12);
        });
        assertEquals("Invalid values", exception.getMessage());
    }

    @Test
    public void testMonthlyPaymentConTasaNegativaLanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(10000, -0.05, 12);
        });
        assertEquals("Invalid values", exception.getMessage());
    }

    @Test
    public void testMonthlyPaymentConMesesCeroLanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(10000, 0.05, 0);
        });
        assertEquals("Invalid values", exception.getMessage());
    }

    @Test
    public void testMonthlyPaymentConMesesNegativosLanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(10000, 0.05, -12);
        });
        assertEquals("Invalid values", exception.getMessage());
    }

    // PRUEBAS ADICIONALES DE VALORES EXTREMOS

    @Test
    public void testCalculateCompoundConValoresExtremos() {
        double resultado = calculator.calculateCompound(1, 1, 10); // 100% de interés
        double esperado = 1 * Math.pow(2, 10); // 1024
        assertEquals(esperado, resultado, 0.001, "Debe manejar correctamente tasas del 100%");
    }

    @Test
    public void testMonthlyPaymentConPlazoMuyLargo() {
        double resultado = calculator.monthlyPayment(200000, 0.03, 360); // 30 años
        double esperado = 843.21; // Valor de referencia
        assertEquals(esperado, resultado, 0.01, "Debe calcular correctamente préstamos a largo plazo");
    }
}