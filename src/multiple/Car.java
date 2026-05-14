package multiple;

public interface Car extends Vehicle
{
	default void start()
	{
		Vehicle.super.start();
		System.out.println("Car is startting");
	}
}
