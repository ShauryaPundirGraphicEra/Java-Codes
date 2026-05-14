package multiple;

public class Hybrid implements Car ,Truck {

	public void start()
	{
		System.out.println("Hybrid class ");
	    Car.super.start();
	    Truck.super.start();
	}

}
