package multiple;

public interface Truck extends Vehicle {
      default void start()
      {
    	  Vehicle.super.start();
    	  System.out.println("Truck is starting");
    	  
      }
}
