package WorkingAirConditioner;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ACTest {
    AC myAc;

    @BeforeEach
    void setUp(){

        myAc = new AC();
    }

   @Test
    public void testThatACExists(){
       assertNotNull(myAc);

   }

   @Test
    public void testThatACIsOff(){
        assertTrue (myAc.isOff());
   }

   @Test
    public void testThatMyAC_WhenTurnedOn_ShouldBeOn(){
        myAc.turnOnAC();
        assertFalse(myAc.isOff());
   }

    @Test
    public void testThatMyACIsOn_IncreaseTemperature_IncrementsByOne() {
        myAc.turnOnAC();
        assertFalse(myAc.isOff());
        myAc.increaseTemperature();
        assertEquals(25, myAc.getTemperature());

    }
    @Test
    public void myACIsOff_temperatureShouldNotIncrease(){
        assertTrue(myAc.isOff());
        myAc.inceaseTemperature();
        assertEquals(-1, myAc.getTemperature());
    }
    @Test
    public void temperatureIs24Deg_DecreaseTemperature_TemperatureDecreasesByOne(){
        myAc.turnOnAC();
        myAc.decreaseTemperature();
        assertEquals(23, myAc.getTemperature());
    }
    @Test
    public void temperatureIs24Deg_DecreaseTemperature_TemperatureShouldNotGoBelow16(){
        myAc.turnOnAC();
        for(int count = 0; count < 9; count++){myAc.decreaseTemperature();}
        assertEquals(16, myAc.getTemperature());
    }

}
