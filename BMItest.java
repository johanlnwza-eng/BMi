import static org.junit.Assert.assertEquals;
import org.junit.Test;
 
public class BloodPressureCalculatorTest {
    @Test
    public void normalBloodPressure() {
        BloodPressureCalculator calc = new BloodPressureCalculator();
        assertEquals(83.3, calc.calculateMAP(110, 70), 0.001);
        assertEquals("NORMAL", String.valueOf(calc.classify(110, 70)));
    }
}
