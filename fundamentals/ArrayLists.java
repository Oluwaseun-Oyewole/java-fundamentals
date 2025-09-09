package fundamentals;
import java.util.ArrayList;

public class ArrayLists {

	public static void main(String[] args) {
//		ArrayList is re-sizeable array unlike standard array and it only stores reference data types.
		ArrayList<String> food = new ArrayList<String>();
		
		food.add("Sphagetti");
		food.add("Hambugger");
		food.add("Pizza");
		
		food.set(0, "Sushi"); //works like a replace
		food.remove(0);
		food.clear();
		
		for(int index=0; index<food.size(); index++) {
			System.out.println(food.get(index));
		}

		//		2D ArrayLists
		ArrayList<ArrayList<String>> groceryLists = new ArrayList<ArrayList<String>>();
		ArrayList<String> bakeryLists = new ArrayList<String>();
		
		bakeryLists.add("Pasta");
		bakeryLists.add("Garlic bread");
				
		ArrayList<String> itemsList = new ArrayList<String>();
		
		itemsList.add("Soap"); 
		itemsList.add("Detergents");
		
		groceryLists.add(bakeryLists);
		
		System.out.print(groceryLists.get(0).get(1));
	}

}
