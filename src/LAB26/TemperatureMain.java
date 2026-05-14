package LAB26;

import java.util.Scanner;

abstract class Temperature {
    double temp;

    void settemp(double temp1) {
        temp = temp1;
    }

    abstract void changetemp();
}

class Faren_to_Celci extends Temperature {
    Faren_to_Celci(double a) {
        this.settemp(a);
    }

    void changetemp() {
        temp = (5.0 / 9) * (temp - 32);
        this.settemp(temp);
        System.out.println("Fahrenheit to Celsius: " + temp);
    }
}

class Celci_to_Faren extends Temperature {
    Celci_to_Faren(double a) {
        this.settemp(a);
    }

    void changetemp() {
        temp = (9.0 / 5) * temp + 32;
        this.settemp(temp);
        System.out.println("Celsius to Fahrenheit: " + temp);
    }
}

public class TemperatureMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Convert Fahrenheit to Celsius
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = sc.nextDouble();
        Faren_to_Celci farenToCelci = new Faren_to_Celci(fahrenheit);
        farenToCelci.changetemp();

        // Convert Celsius to Fahrenheit
        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();
        Celci_to_Faren celciToFaren = new Celci_to_Faren(celsius);
        celciToFaren.changetemp();

        sc.close();
    }
}


