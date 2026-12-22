package cl.ufro.isoft.parking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PenaltyCalculatorTest {

    private PenaltyCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new PenaltyCalculator();
    }

    // camino 1: 1 -> 10
    @Test
    void path1_shouldReturnZeroWhenNoExcessMinutes() {
        assertEquals(0, calculator.calculate(0, false, false));
    }

    // camino 2: 1 -> 2 -> 3 -> 6 -> 8 -> 10
    @Test
    void path2_shouldChargeBasePenaltyWhenExcessIsUpTo60AndNoSurcharges() {
        assertEquals(5000, calculator.calculate(30, false, false));
    }

    // camino 3: 1 -> 2 -> 3 -> 6 -> 7 -> 10
    @Test
    void path3_shouldAddReservedZonePenalty() {
        assertEquals(15000, calculator.calculate(30, false, true));
    }

    // camino 4: 1 -> 2 -> 3 -> 6 -> 8 -> 9 -> 10
    @Test
    void path4_shouldAddRepeatOffenderPenaltyWhenNotReservedZone() {
        assertEquals(9000, calculator.calculate(30, true, false));
    }

    // camino 5: 1 -> 2 -> 3 -> 4 -> 5 -> 3 -> 6 -> 8 -> 10
    @Test
    void path5_shouldIterateWhileLoopAndExitByMinutes() {
        assertEquals(8000, calculator.calculate(90, false, false));
    }

    // camino 6: 1 -> 2 -> (3 -> 4 -> 5)^5 -> 3 -> 4 -> 6 -> 8 -> 10
    @Test
    void path6_shouldExitWhileLoopWhenPenaltyCapIsReached() {
        assertEquals(20000, calculator.calculate(400, false, false));
    }
}