package Bike;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BikeTest {
    Bike bike;

    @BeforeEach
    void setUp() {

          bike = new Bike();
    }

    @Test
    void testThatBikeExist(){
         assertNotNull(bike);
    }

    @Test
    void testThatBikeIsOn(){
         bike.turnOn();
        assertTrue(bike.isOn());
    }

    @Test
    void testThatBikeIsOff(){
         bike.turnOff();
        assertTrue(bike.isOn());
    }

    @Test
    void testThatBike_WhenBikeIsOnGearOne_Accelerate_SpeedIncreaseByOne(){
        bike.turnOn();
         assertEquals(16, bike.accelerate(15));

    }

    @Test
    void testThatBike_WhenBikeIsOnGearTwo_Accelerate_SpeedIncreaseByTwo(){
        bike.turnOn();
         assertEquals(26, bike.increaseByGearTwo(24));
    }

    @Test
    void testThatBike_WhenBikeIsOnGearThree_Accelerate_SpeedIncreaseByThree(){
        bike.turnOn();
         assertEquals(38,bike.increaseByGearThree());
    }

    @Test
    void testThatBike_WhenBikeIsOnGearFour_Accelerate_SpeedIncreaseByFour(){
        bike.turnOn();
         assertEquals(48,bike.increaseByGearFour());

    }
    @Test
    void testThatBike_WhenBikeIsOnGearOne_DeceleratesInDecrement(){
        bike.turnOn();
        assertEquals(14,bike.decelerate(15));

    }


    @Test
    void testThatBike_WhenBikeIsOnGearTwo_DeceleratesInDecrement(){
        bike.turnOn();
        assertEquals(21,bike.decelerate(22));

    }
    @Test
    void testThatBike_WhenBikeIsOnGearThree_DeceleratesInDecrement(){
        bike.turnOn();
        assertEquals(31,bike.decelerate(32));
    }
    @Test
    void testThatBike_WhenBikeIsOnGearFour_DeceleratesInDecrement(){
        bike.turnOn();
        assertEquals(39,bike.decelerate(40));
    }
    @Test
    void testThatBike_WhenSpeedIsBetween0And20_GearShouldBeOn(){
        bike.turnOn();
         assertEquals(20,bike.getGearOne(20));
    }
    @Test
    void testThatBike_WhenSpeedIsBetween21And30_GearShouldBeOn(){
        bike.turnOn();
        assertEquals(30,bike.getGearOne(30));

    }
    @Test
    void testThatBike_WhenSpeedIsBetween31And40_GearShouldBeOn(){
        bike.turnOn();
        assertEquals(40,bike.getGearOne(40));
    }
    @Test
    void testThatBike_WhenSpeedIsBetween41AndAbove_GearShouldBeOne(){
        bike.turnOn();
        assertEquals(41,bike.getGearOne(41));
    }

}
