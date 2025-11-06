package es.upm.grise.profundizacion.cruiseControl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class CruiseControlTest {

    private CruiseControl cruiseControl;
    private Speedometer speedometer;

    @BeforeEach
    public void setUp() {
        speedometer = Mockito.mock(Speedometer.class);
        cruiseControl = new CruiseControl(speedometer);
    }

    @Test
    public void testSetSpeedSet() throws Exception {
        cruiseControl.setSpeedSet(50);
        assertEquals(50, cruiseControl.getSpeedSet());
    }

    @Test
    public void testSetSpeedIncorrect() {
        assertThrows(IncorrectSpeedSetException.class, () -> cruiseControl.setSpeedSet(-2));
    }

    @Test
    public void testSetSpeedAboveLimit() {
        cruiseControl.setSpeedLimit(80);
        assertThrows(SpeedSetAboveSpeedLimitException.class, () -> cruiseControl.setSpeedSet(100));
    }

    @Test
    public void testSetSpeedValid() throws Exception {
        cruiseControl.setSpeedLimit(100);
        cruiseControl.setSpeedSet(90);
        assertEquals(90, cruiseControl.getSpeedSet());
    }
}
