import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class LogicTest {

	Logic myLogic = new Logic();
	@Test
	void verifyPassengerTest() {
		boolean result = myLogic.verifyPassenger("Aidar", "Mamaturaimov");
		assertEquals(false,result);
	
	}

}
