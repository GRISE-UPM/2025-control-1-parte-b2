package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import es.upm.grise.profundizacion.exceptions.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.exceptions.SpeedSetAboveSpeedLimitException;

class CruiseControlTest {
	
	@Test
	void constructorCruiseControlSinFallo() {
		Speedometer speedometer = mock(Speedometer.class);
		CruiseControl c = new CruiseControl(speedometer);
		assertEquals(c.getSpeedLimit(), null);
		assertEquals(c.getSpeedSet(), null);
	}
	
	@Test
	void speedSetMenorCero() throws SpeedSetAboveSpeedLimitException, 
	IncorrectSpeedSetException{
		Speedometer speedometer = mock(Speedometer.class);
		CruiseControl c = new CruiseControl(speedometer);
		
	    assertThrows(IncorrectSpeedSetException.class, () -> c.setSpeedSet(-10));					
	}
	
	@Test
	void speedSetIgualCero() throws SpeedSetAboveSpeedLimitException, 
	IncorrectSpeedSetException{
		Speedometer speedometer = mock(Speedometer.class);
		CruiseControl c = new CruiseControl(speedometer);
		
	    assertThrows(IncorrectSpeedSetException.class, () -> c.setSpeedSet(0));					
	}
	
	@Test
	void speedSetSuperaLimit() throws SpeedSetAboveSpeedLimitException, 
	IncorrectSpeedSetException{
		Speedometer speedometer = mock(Speedometer.class);
		CruiseControl c = new CruiseControl(speedometer);
		
		// Se fija un limite de velocidad de 30
		c.setSpeedLimit(30);
		
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> c.setSpeedSet(31));
		
		
	}
	
	@Test
	void speedSetIgualaLimit() throws SpeedSetAboveSpeedLimitException, 
	IncorrectSpeedSetException{
		Speedometer speedometer = mock(Speedometer.class);
		CruiseControl c = new CruiseControl(speedometer);
		
		// Se fija un limite de velocidad de 30
		c.setSpeedLimit(30);
		c.setSpeedSet(30);
		
		// Se comprueba
		assertEquals(c.getSpeedSet(), 30);
		
		
	}
	
	
	
	
}
