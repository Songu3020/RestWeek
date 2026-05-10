package WorkingAirConditioner;

import org.junit.jupiter.api.Test;

public class AC {

    private boolean powerOn;
    private int temperature = 24;

    public boolean isOff() {
        return !powerOn;
    }

    public boolean isOn() {
        return powerOn;
    }

    public boolean turnOff() {
        return powerOn = false;
    }

    public void turnOnAC() {
        powerOn = true;
    }

    public void increaseTemperature() {
        if(powerOn == false) return;
        
        if(temperature == 30) return;
        temperature += 1;
    }

    public int getTemperature() {
        if(powerOn == true) {
            return temperature;
        }
        return - 1;
    }

    public int inceaseTemperature() {
        return temperature;
    }

    public void decreaseTemperature() {
        if(powerOn == false) return;
        if(temperature == 16)return;
        temperature -= 1;
    }

    }



