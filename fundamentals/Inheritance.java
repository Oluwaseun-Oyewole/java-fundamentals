package fundamentals;
class Animal {
	  private String name;
	  int age;

	  public Animal(String name, int age) {
	    this.name = name;
	    this.age=age;
	  }

	  public void eat() {
	    System.out.println(name + " is eating");
	  }

	  public void sleep() {
	    System.out.println(name + " is sleeping");
	  }

	  public String getName() {
	    return this.name;
	  }
	}
    
class Dog extends Animal {
	

//	Constructor
	  public Dog(String name, int age) {
// this refers to the parent class (Animal)
	    super(name, age);
	  }

	  public void bark() {
	    System.out.println(getName() + " is barking");
	    System.out.print(super.getName());
	  }
	  
//	  method overriding
	  public void eat() {
		    System.out.println(getName() + " is eating");
	  }
}

public class Inheritance {
	public static void main(String[] args) {
		 Dog dog = new Dog("Rex",2);
		    dog.eat();
		    dog.sleep(); 
		    dog.bark(); 
		
	}
}

