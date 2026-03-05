package practice;

import java.util.Scanner;

public class SmartLamp extends ElectronicDevice {
    private int brightness;
    static SmartLamp smartLamp1 = new SmartLamp();

    public void changeBrightness() {
        Scanner neededBrightness = new Scanner(System.in);
        System.out.println("Enter needed brightness: ");
        int num1 = neededBrightness.nextInt();
        if (num1 > 100) {

            System.out.println("Error: Brightness cannot be more than 100!");
        }
        else if ((num1 >= 0  && smartLamp1.getDeviceStatus())) {
            System.out.println("Ur brightness level is: " + num1);
        } else {
            System.out.println("Ur device activity status is: " + smartLamp1.getDeviceStatus() + "\nPlease turn on device!");
        }
    }

    public static void main(String[] args) {
        smartLamp1.turOn();
        //smartLamp1.turnOff();
        smartLamp1.changeBrightness();
    }
}

