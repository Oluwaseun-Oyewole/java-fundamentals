package fundamentals;
class Person {
	  private String name;
	  static int age=50;
	  static int noOfPerson;

	  public Person(String name, int age) {
	    this.name = name;
	    this.age = age;
	    noOfPerson++;
	  }

	  // Getters and setters
	  public String getName() {
	    return name;
	  }
	

	  public String setName(String name) {
	   return this.name = name;
	  }

	  public int getAge() {
	    return age;
	  }

	  public void setAge(int age) {
	    this.age = age;
	  }
}

public class StaticModifier{

	public static void main(String[] args) {
		Person person = new Person("Seun", 60);
		Person person1 = new Person("Sam", 80);
		System.out.println(Person.age);
		System.out.println(Person.noOfPerson);
		
	}
	
	
}

