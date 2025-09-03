package fundamentals;
class AgegePizza{
	String bread;
	String sauce;
	String extra;
	 
//	constructor
	AgegePizza(String bread, String sauce, String extra){
		this.bread =bread;
		this.sauce = sauce;
		this.extra = extra;
	}
	
	AgegePizza(String bread, String sauce){
		this.bread =bread;
		this.sauce = sauce; 
	}
	
	public String toString() {
		return "Your ingredients are: "+this.bread+" "+this.sauce;
	}
	
}

public class ToString {

	public static void main(String[] args) {
		AgegePizza pizza = new AgegePizza("Agege bread", "Beans sauce");
		System.out.print(pizza.toString());
		System.out.print(pizza);
		
	}
	
}
