package cl.ufro.isoft.parking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ParkingFeeCalculatorTest {

    private ParkingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ParkingFeeCalculator();
    }

    // duracion entre 0 y 1440
    @Test
    void shouldThrowExceptionWhenMinutesIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(-1, "CAR", false));
    }

    @Test
    void shouldThrowExceptionWhenMinutesExceeds1440() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(1441, "CAR", false));
    }

    @Test
    void shouldApplyDailyCapAtMaxValidDuration() {
        assertEquals(9600, calculator.calculate(1440, "CAR", false));
    }

    // tiempo gratis hasta 15 minutos
    @Test
    void shouldChargeZeroForZeroMinutes() {
        assertEquals(0, calculator.calculate(0, "CAR", false));
    }

    @Test
    void shouldChargeZeroForExactly15MinutesCar() {
        assertEquals(0, calculator.calculate(15, "CAR", false));
    }

    @Test
    void shouldChargeZeroForExactly15MinutesMotorcycle() {
        assertEquals(0, calculator.calculate(15, "MOTORCYCLE", false));
    }

    @Test
    void shouldChargeZeroForExactly15MinutesPickupOnWeekend() {
        assertEquals(0, calculator.calculate(15, "PICKUP", true));
    }

    // cobro por hora y validación de tipo de vehículo
    @Test
    void shouldChargeOneHourFor16MinutesCar() {
        assertEquals(1200, calculator.calculate(16, "CAR", false));
    }

    @Test
    void shouldChargeOneHourForExactly60MinutesCar() {
        assertEquals(1200, calculator.calculate(60, "CAR", false));
    }

    @Test
    void shouldChargeTwoHoursFor61MinutesCar() {
        assertEquals(2400, calculator.calculate(61, "CAR", false));
    }

    @Test
    void shouldChargeTwoHoursFor90MinutesCar() {
        assertEquals(2400, calculator.calculate(90, "CAR", false));
    }

    @Test
    void shouldChargeTwoHoursFor90MinutesMotorcycle() {
        assertEquals(1200, calculator.calculate(90, "MOTORCYCLE", false));
    }

    @Test
    void shouldChargeTwoHoursFor90MinutesPickup() {
        assertEquals(3000, calculator.calculate(90, "PICKUP", false));
    }

    @Test
    void shouldThrowExceptionForUnknownVehicleType() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(60, "TRUCK", false));
    }

    @Test
    void shouldThrowExceptionForNullVehicleType() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(60, null, false));
    }

    @Test
    void shouldThrowExceptionForEmptyVehicleType() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(60, "", false));
    }

    // maximo diario 8 horas
    @Test
    void shouldChargeEightHoursExactForCar() {
        assertEquals(9600, calculator.calculate(480, "CAR", false));
    }

    @Test
    void shouldApplyDailyCapForCarOverEightHours() {
        assertEquals(9600, calculator.calculate(481, "CAR", false));
    }

    @Test
    void shouldChargeEightHoursExactForMotorcycle() {
        assertEquals(4800, calculator.calculate(480, "MOTORCYCLE", false));
    }

    @Test
    void shouldApplyDailyCapForMotorcycleOverEightHours() {
        assertEquals(4800, calculator.calculate(481, "MOTORCYCLE", false));
    }

    @Test
    void shouldApplyDailyCapForPickupOverEightHours() {
        assertEquals(12000, calculator.calculate(600, "PICKUP", false));
    }

    // recargo 20%
    @Test
    void shouldApplyWeekendSurchargeForMotorcycle() {
        assertEquals(1440, calculator.calculate(90, "MOTORCYCLE", true));
    }

    @Test
    void shouldApplyWeekendSurchargeAfterDailyCapForCar() {
        assertEquals(11520, calculator.calculate(600, "CAR", true));
    }

    @Test
    void shouldApplyWeekendSurchargeAfterDailyCapForMotorcycle() {
        assertEquals(5760, calculator.calculate(600, "MOTORCYCLE", true));
    }

    @Test
    void shouldApplyWeekendSurchargeAfterDailyCapForPickup() {
        assertEquals(14400, calculator.calculate(600, "PICKUP", true));
    }
}