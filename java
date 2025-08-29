package trip;

import java.util.Scanner;

public class Travel {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		// Prompt user to enter mph and miles
		System.out.print("Enter MPH and Miles: ");
		double mph = input.nextDouble();
		double miles = input.nextDouble();
		
		// Compute hours
		double hours = (miles / mph);
		
		//Display result
		System.out.println ("Travel time: " + hours + "hours" );
	}

}
