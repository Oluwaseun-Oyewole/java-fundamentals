package fundamentals;
class Person {
	  private String name;
	  private int age;

	  public Person(String name, int age) {
	    this.name = name;
	    this.age = age;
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

public class Objects {

	public static void main(String[] args) {
		
		Person[] people = new Person[3];
		people[0] = new Person("Seun", 95);
		people[1] = new Person("Sam", 96); 
		people[2] = new Person("Oyewole", 97);
		
		System.out.print(people[1].getName());
		
		for(int index=0; index<people.length; index++) {
			System.out.println(people[index].getAge());
		}
	}
	
	
}

