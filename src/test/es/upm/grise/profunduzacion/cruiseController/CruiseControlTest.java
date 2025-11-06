package es.upm.grise.profundizacion.cruiseControl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import es.upm.grise.profundizacion.exceptions.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.exceptions.SpeedSetAboveSpeedLimitException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CruiseControlTest {
    private CruiseControl cruiseControl;

    @Mock
    private Speedometer speedometer;

    @BeforeEach
    void setUp() {
        cruiseControl = new CruiseControl(speedometer);
    }

    @Test
    @DisplayName("IncorrectSpeedSetException si se setea la velocidad <= 0")
    void testThrowsIncorrectSpeedSetException() {
        assertThrows(IncorrectSpeedSetException.class, () -> cruiseControl.setSpeedSet(0));
        assertThrows(IncorrectSpeedSetException.class, () -> cruiseControl.setSpeedSet(-20));
    }

    @Test
    @DisplayName("SpeedSetAboveSpeedLimitException si se setea la velocidad > límite")
    void testThrowsSpeedSetAboveSpeedLimitException() {
        cruiseControl.setSpeedLimit(50);
        assertThrows(SpeedSetAboveSpeedLimitException.class, () -> cruiseControl.setSpeedSet(60));
    }

    @Test
    @DisplayName("Si no hay limite, acepta cualquier velocidad positiva")
    void testSetSpeedWithoutLimitAcceptsAnyPositiveSpeed() {
        assertDoesNotThrow(() -> cruiseControl.setSpeedSet(150));
    }

    @Test
    @DisplayName("No lanza excepcion si la velocidad es permitida")
    void testSetSpeedInLimitsDoesntThrow() {
        cruiseControl.setSpeedLimit(80);
        assertDoesNotThrow(() -> cruiseControl.setSpeedSet(50));
        assertDoesNotThrow(() -> cruiseControl.setSpeedSet(80));
    }

    @Test
    @DisplayName("Comprueba getSpeedSet")
    void testGetSpeedSetReturnsCorrectValue() throws Exception {
        cruiseControl.setSpeedLimit(130);
        cruiseControl.setSpeedSet(110);
        assertEquals(110, cruiseControl.getSpeedSet());
    }

    @Test
    @DisplayName("Comprueba setSpeedLimit")
    void testSetSpeedLimitWorksCorrectly() {
        cruiseControl.setSpeedLimit(120);
        assertEquals(120, cruiseControl.getSpeedLimit());
    }
}