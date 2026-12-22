package cl.ufro.isoft.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

class ParkingFeeCalculatorTest {

    private final ParkingFeeCalculator calculator = new ParkingFeeCalculator();

    @Test
    void cp01NegativeMinutesThrows() {
        try {
            calculator.calculate(-1, "CAR", false);
            fail("Se esperaba IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Minutes must be between 0 and 1440", e.getMessage());
        }
    }

    @Test
    void cp02FifteenMinutesIsFree() {
        assertEquals(0, calculator.calculate(4, "CAR", false));
    }

    @Test
    void cp03OneHour() {
        assertEquals(1200, calculator.calculate(60, "CAR", false));
    }

    @Test
    void cp04NullVehicleTypeThrows() {
        try {
            calculator.calculate(60, null, false);
            fail("Se esperaba IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid vehicle type", e.getMessage());
        }
    }

    @Test
    void cp05SevenHoursBelowCap() {
        assertEquals(8400, calculator.calculate(420, "CAR", false));
    }

    @Test
    void cp06WeekendSurcharge() {
        assertEquals(1440, calculator.calculate(90, "MOTORCYCLE", true));
    }

    @Test
    void cp07SurchargeAfterCap() {
        assertEquals(5760, calculator.calculate(481, "MOTORCYCLE", true));
    }

    @Test
    void cp08FirstChargedMinuteOnWeekend() {
        assertEquals(1440, calculator.calculate(16, "CAR", true));
    }
}