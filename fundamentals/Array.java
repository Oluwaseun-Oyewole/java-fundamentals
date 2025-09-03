package fundamentals;
public class Array {

	public static void main(String[] args) {
//		String[] cars = {"Benz", "Ferrari", "Mercedes"};
////		String [] cars = new String[5];	
//		
//		for(int car=0; car<cars.length; car++) {
//			System.out.println(cars[car]);
//			
//		}

//		2D Arrays		
		String[][] cars = new String[3][3];
		
		cars[0][0] = "Benz";
		cars[0][1] = "Ferrari";	
		cars[0][2] = "Mercedes";
		cars[1][0] = "Lambo";
		cars[1][1] = "Camaro";
		cars[1][2] = "Tesla";
		
		for (int i=0; i<cars.length; i++) {
			System.out.println();
			for (int j=0; j<cars[i].length; j++) {
				System.out.println(cars[i][j]);
			}
		}
			
				
	}

}
