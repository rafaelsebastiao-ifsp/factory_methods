package src.exc;

public class InvalidDeviceException extends RuntimeException {

    public InvalidDeviceException(String deviceName){
        super(String.format("The device called %s doesn't exists!", deviceName));
    }
    
}
