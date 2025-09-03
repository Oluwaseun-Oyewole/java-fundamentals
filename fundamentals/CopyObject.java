package fundamentals;
class Animal {
	  private String name;
	  int age;

	  public Animal(String name, int age) {
	    this.name = name;
	    this.age=age;
	  }	 

    //   instantiate copy constructor 
    Animal(Animal a){
		  this.copy(a);
	  } 
	  public void setName(String name) {
		  this.name= name;   
	  }	  
	  public void setAge(int age) {
		  this.age = age;	   
	  }	  
	  public String getAnimalName () {
		 return name;
	  }	  
	  public int getAnimalAge () {
			return this.age;
	  }	  
	  public void copy(Animal a) {
		  this.setName(a.getAnimalName());
		  this.setAge(a.getAnimalAge());
	  }
	  
	}


public class CopyObject {	
	public static void main(String[] args) {
	Animal animal1 = new Animal("Dog", 2);
	Animal animal2 = new Animal("Cat", 3);

	animal2.copy(animal1);

	System.out.println(animal1.age);
	System.out.println(animal2.age);		
	}	
}