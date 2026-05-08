package src.devices;

public abstract class Device{
    private String name;
    private double value;

    public Device(String name, double value){
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public double getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Device [name=" + name + ", value=" + value + "]";
    }

    

}