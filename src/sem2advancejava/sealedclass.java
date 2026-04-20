package sem2advancejava;
sealed class Vehicle permits Car,Bike{
	 public void start() {
		 System.out.println("Vehicle started");
	 }
}
final class Car extends Vehicle{
	public void run() {
		System.out.println("car is running");
	}
}
//non-sealed class Bike extends Vehicle{
sealed class Bike extends Vehicle permits Scooter{
	public void run() {
		System.out.println("Bike is running");
	}
}
final class Scooter extends Bike{
	
}
public class sealedclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle v=new Vehicle();
		v.start();
		Car c=new Car();
		c.run();
		Bike b=new Bike();
		b.run();
	}

}
