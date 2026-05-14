package LAB26;

import java.util.Scanner;

// Define the interface
interface Shapee {
    void displayVolume();
}

// Class for Cone
class Cone implements Shapee {
    private double radius;
    private double height;

    Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public void displayVolume() {
        double volume = (Math.PI * radius * radius * height) / 3;
        System.out.println("Volume of the Cone: " + volume);
    }
}

// Class for Hemisphere
class Hemisphere implements Shapee {
    private double radius;

    Hemisphere(double radius) {
        this.radius = radius;
    }

    @Override
    public void displayVolume() {
        double volume = (2 * Math.PI * Math.pow(radius, 3)) / 3;
        System.out.println("Volume of the Hemisphere: " + volume);
    }
}

// Class for Cylinder
class Cylinder implements Shapee {
    private double radius;
    private double height;

    Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public void displayVolume() {
        double volume = Math.PI * radius * radius * height;
        System.out.println("Volume of the Cylinder: " + volume);
    }
}

public class VolumeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get dimensions for Cone
        System.out.print("Enter radius of the cone: ");
        double coneRadius = scanner.nextDouble();
        System.out.print("Enter height of the cone: ");
        double coneHeight = scanner.nextDouble();
        Cone cone = new Cone(coneRadius, coneHeight);

        // Get dimensions for Hemisphere
        System.out.print("Enter radius of the hemisphere: ");
        double hemisphereRadius = scanner.nextDouble();
        Hemisphere hemisphere = new Hemisphere(hemisphereRadius);

        // Get dimensions for Cylinder
        System.out.print("Enter radius of the cylinder: ");
        double cylinderRadius = scanner.nextDouble();
        System.out.print("Enter height of the cylinder: ");
        double cylinderHeight = scanner.nextDouble();
        Cylinder cylinder = new Cylinder(cylinderRadius, cylinderHeight);

        // Display volumes
        System.out.println();
        cone.displayVolume();
        hemisphere.displayVolume();
        cylinder.displayVolume();

        scanner.close();
    }
}
