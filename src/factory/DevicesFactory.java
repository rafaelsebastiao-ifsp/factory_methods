package src.factory;

import src.devices.Desktop;
import src.devices.Device;
import src.devices.Smarthphone;
import src.devices.Tablet;
import src.exc.InvalidDeviceException;

public class DevicesFactory {

    public static Device getDevice(String name) throws InvalidDeviceException{
        Device selectedDevice = null;

        switch(name){
            case "smarthphone":
                selectedDevice = new Smarthphone();
            break;

            case "tablet":
                selectedDevice = new Tablet();
            break;

            case "desktop":
                selectedDevice = new Desktop();
            break;

            default:
                throw new InvalidDeviceException(name);
        }
        
        return selectedDevice;
    }



}
