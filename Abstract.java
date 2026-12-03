//Example :-  Smart Home Automation System

/*
Abstraction in Java is a core Object-Oriented Programming (OOP) concept that hides internal implementation details and exposes
 only essential functionality to the user.


## Abstract Class vs. Interface

| Feature | Abstract Class | Interface |
| :--- | :--- | :--- |
| **Keyword**           |                `abstract class`                           |                             `interface` |
| **Inheritance**       | A class can extend only one abstract class.               |           A class can implement multiple interfaces. |
| **Methods**           | Can have both abstract and regular methods.               |           Abstract by default (plus `default`, `static`, `private`). |
| **Variables**         | Can have instance variables (mutable state).              |           Only `public static final` constants. |
| **Constructors**      | Can have constructors. | Cannot have constructors.        |
| **Best Used For**     | Sharing common code/state among closely related classes.  |           Defining a common capability across unrelated classes. |



Key Benefits

• Reduces complexity. Users interact with simple, high-level methods without worrying about complex underlying logic.
• Improves maintainability. You can update the internal implementation of a subclass without breaking the code that calls it.
• Enforces structure. Guarantees that subclasses implement required methods consistently

*/


//Interface: Defines a capability that only some devices hava
interface WifiConnectable{
    void connectToWifi(String network);
}
// Abstract class: Blueprint for all smart devices
abstract class SmartDevice{
    protected String deviceName;
    protected  boolean  isOn;

    public SmartDevice(String deviceName){
        this.deviceName = deviceName;
        this.isOn = false;
    }


    //Concrete method : Shared logic across all devices
    public void togglePower(){
        isOn = !isOn;
        System.out.println(deviceName + " is now " + (isOn ? "ON" : "OFF"));
    }


    //Abstract method: Every Device Works differently
    public abstract void operate();
}


//Concrete subclass 1: Inherits SmartDevice and implements WiFiConnectable 
class SmartLight extends SmartDevice implements WifiConnectable{
    private int brightness;

    public SmartLight(String deviceName, int brightness){
        //The super keyword in Java is a reference variable used to
        //  refer to the immediate parent (superclass) object.
        super(deviceName);
        this.brightness = brightness;
    }
    @Override 
    public void connectToWifi(String networkName){
        System.out.println(deviceName + " connected to Wi-Fi: " + networkName);
    }

    @Override
    public void operate() {
        if (isOn) {
            System.out.println(deviceName + " is glowing at " + brightness + "% brightness.");
        } else {
            System.out.println("Turn on " + deviceName + " first.");
        }
    }
}

// Concrete Subclass 2: Inherits SmartDevice and implements WiFiConnectable
class SmartThermostat extends SmartDevice implements WifiConnectable {
    private double temperature;

    public SmartThermostat(String deviceName, double temperature) {
        super(deviceName);
        this.temperature = temperature;
    }

    @Override
    public void connectToWifi(String networkName) {
        System.out.println(deviceName + " synced with Wi-Fi: " + networkName);
    }

    @Override
    public void operate() {
        if (isOn) {
            System.out.println(deviceName + " is regulating room temperature to " + temperature + "°C.");
        } else {
            System.out.println("Turn on " + deviceName + " first.");
        }
    }
}

//Main Class: Demonstrates abstraction in action
public class Abstract {
    public static void main(String[] args) {
        SmartDevice livingRoomLight = new SmartLight("Living Room Light", 80);
        SmartDevice bedroomAC = new SmartThermostat("Bedroom Thermostat", 22.5);
    
        livingRoomLight.togglePower();
        livingRoomLight.operate();

        System.out.println("---");

        bedroomAC.togglePower();
        bedroomAC.operate();

        // Using the interface reference
        WifiConnectable wifiLight = (WifiConnectable) livingRoomLight;
        wifiLight.connectToWifi("Home_Fiber_5G");
    }
}


// OUTPUT :-
/*

Living Room Light is now ON
Living Room Light is glowing at 80% brightness.
---
Bedroom Thermostat is now ON
Bedroom Thermostat is regulating room temperature to 22.5°C.
Living Room Light connected to Wi-Fi: Home_Fiber_5G

*/