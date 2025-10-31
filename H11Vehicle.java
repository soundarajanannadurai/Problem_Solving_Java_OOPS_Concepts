package com.HandeOnallpn;

interface vehicles{
	void start();
	void stop();
}
interface Electricvehicle{
	void charge();
}
interface Gasvehicle{
	void refuel();
}
class Electriccar implements vehicles,Electricvehicle{
	public void start() {
		System.out.println("Electric car is start");
	}
	public void stop() {
		System.out.println("Electric car is stoped");
	}
	public void charge() {
		System.out.println("Electric car is charging");
	}
}
class GasMotorcycle implements vehicles,Gasvehicle{
	public void start() {
		System.out.println("motor cycle is start");
	}
	public void stop() {
		System.out.println("motor cycle is stoped");
	}
	public void refuel() {
		System.out.println("motor cycle is refueling");
	}
}
public class H11Vehicle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Electriccar e=new Electriccar();
		GasMotorcycle g=new GasMotorcycle();
		e.start();
		e.stop();
		e.charge();
		g.start();
		g.stop();
		g.refuel();
	}

}
