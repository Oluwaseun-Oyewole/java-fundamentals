package fundamentals;

// with abstract modifier you can prevent the class from being instantiated,
// to simply put, you can not no longer create an instance of the car
abstract class Vehicle{
    abstract void go();
}
class Car extends Vehicle{

    @Override
    void go() {
        System.err.println("Go.....");
    }
    
}

public class AbstractJava {
    public static  void  main(){
        Car car = new Car();
        car.go();
        // Vehicle vehicle = new Vehicle();
    }
    
}
