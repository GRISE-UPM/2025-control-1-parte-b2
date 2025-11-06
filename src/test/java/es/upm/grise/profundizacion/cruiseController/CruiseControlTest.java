package es.upm.grise.profundizacion.cruiseController;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import es.upm.grise.profundizacion.exceptions.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.exceptions.SpeedSetAboveSpeedLimitException;

class CruiseControlTest{

	CruiseControl control;

	@BeforeEach
	public void setup(){
		control = new CruiseControl(mock(Speedometer.class));
	}

	@Test
	public void cruiseControlConstructorTest(){
		assertEquals(null, control.getSpeedSet());
		assertEquals(null, control.getSpeedLimit());
	}    

	@Test
	public void setSpeedSetIncorrectSpeedSetExceptionTest(){
		assertThrows(IncorrectSpeedSetException.class, () -> control.setSpeedSet(0));
	}

	@Test
	public void setSpeedLimitTest(){
		control.setSpeedLimit(1);
		assertEquals(1, control.getSpeedLimit());
	}

	@Test
	public void setSpeedSetLimitSpeedSetAboveSpeedLimitExceptionTest(){

		control.setSpeedLimit(1);
		assertEquals(1, control.getSpeedLimit());

		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> control.setSpeedSet(2));
	
	}

	@Test
	public void setSpeedSetTest() throws SpeedSetAboveSpeedLimitException, IncorrectSpeedSetException{

		assertEquals(null, control.getSpeedSet());

		control.setSpeedLimit(5);
		assertEquals(5, control.getSpeedLimit());

		control.setSpeedSet(4);
		assertEquals(4, control.getSpeedSet());
	}
}
