
package tn.enis.calcul;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculMetierTest {

    @Test
    public void testAddition() {
        CalculMetier calcul = new CalculMetier();
        assertEquals(10, calcul.addition(5, 5));
    }

    @Test
    public void testMultiplication() {
        CalculMetier calcul = new CalculMetier();
        assertEquals(25, calcul.multiplication(5, 5));
    }
}
