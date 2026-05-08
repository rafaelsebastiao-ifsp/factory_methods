package src.main;

import src.devices.Device;
import src.factory.DevicesFactory;

public class Main {
    public static void main(String[] args) {
        
        Device smarthphone =  DevicesFactory.getDevice("smarthphone");
        
        Device tablet = DevicesFactory.getDevice("tablet");

        Device desktop = DevicesFactory.getDevice("desktop");

        System.out.println(smarthphone);
        System.out.println(tablet);
        System.out.println(desktop);        


    }
    
}
