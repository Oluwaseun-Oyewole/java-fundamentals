package fundamentals;
//Vehicle class (Superclass)
class Vehicle {
private String brand;
private String model;

public Vehicle(String brand, String model) {
 this.brand = brand;
 this.model = model;
}

public void honk() {
 System.out.println("The vehicle honks");
}

public void displayDetails() {
 System.out.println("Brand: " + brand);
 System.out.println("Model: " + model);
}
}

//Car class (Subclass)
class Carss extends Vehicle {
private int numberOfDoors;

public Carss(String brand, String model, int numberOfDoors) {
 super(brand, model);
 this.numberOfDoors = numberOfDoors;
}

@Override
public void honk() {
 System.out.println("The car beeps");
}

public void displayCarDetails() {
 displayDetails();
 System.out.println("Number of doors: " + numberOfDoors);
}
}

//Truck class (Subclass)
class Truck extends Vehicle {
private int payloadCapacity;

public Truck(String brand, String model, int payloadCapacity) {
 super(brand, model);
 this.payloadCapacity = payloadCapacity;
}

@Override
public void honk() {
 System.out.println("The truck blares its horn");
}

public void displayTruckDetails() {
 displayDetails();
 System.out.println("Payload capacity: " + payloadCapacity + " kg");
}
}

public class Polymorphism {
public static void main(String[] args) {
 Vehicle myCar = new Carss("Toyota", "Corolla", 4);
 Vehicle myTruck = new Truck("Ford", "F-150", 2000);

 myCar.honk(); 
 myCar.displayDetails();

 myTruck.honk();
 myTruck.displayDetails();
}
}