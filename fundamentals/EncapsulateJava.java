package fundamentals;

class Car {
    private String make;
    private String model;
    protected int year;

    public Car(String mae, String model, int year) {
        this.make=make;
        this.model=model;
        this.year=year;
    }

    public String make(){
        return this.model;
    }

    
}

public class EncapsulateJava {
    Car car = new Car("Benz", "Benz", 2020);
    
}
