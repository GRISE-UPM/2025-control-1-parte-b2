package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.exceptions.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.exceptions.SpeedSetAboveSpeedLimitException;

class CruiseControlTest {
	@Test
    public void testConstuctor(){
        CruiseControl cc = new CruiseControl(null);
        assertNull(cc.getSpeedSet());
        assertNull(cc.getSpeedLimit());
    }

    @Test
    public void testSetSpeedSetIncorrectSpeedset(){
        CruiseControl cc = new CruiseControl(null);
        assertThrows(IncorrectSpeedSetException.class, ()-> cc.setSpeedSet(-1));
    }
    
    @Test
    public void testSetSpeedSetIncorrectSpeedsetZero(){
        CruiseControl cc = new CruiseControl(null);
        assertThrows(IncorrectSpeedSetException.class, ()-> cc.setSpeedSet(0));
    }

    @Test
    public void testSetSpeedSetSpeedSetAboveSpeedLimit(){
        CruiseControl cc = new CruiseControl(null);
        cc.setSpeedLimit(10);
        assertThrows(SpeedSetAboveSpeedLimitException.class, ()-> cc.setSpeedSet(11));
    }

    @Test
    public void testSetSpeedSetCorrect() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException{
        CruiseControl cc = new CruiseControl(null);
        cc.setSpeedLimit(10);
        cc.setSpeedSet(9);
        assertEquals(9, cc.getSpeedSet());
    }

    @Test
    public void testSetSpeedLimit() {
        CruiseControl cc = new CruiseControl(null);
        cc.setSpeedLimit(10);
        assertEquals(10, cc.getSpeedLimit());
    }
}
