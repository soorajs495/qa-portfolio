package PackageSub;

import java.util.Scanner;

public class ClassSub {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int x, y, sub;
		Scanner myObj = new Scanner(System.in); // Create a Scanner object
		System.out.println("Enter two integers to calculate their sum:");
		x = myObj.nextInt(); // Read user input
		//System.out.println("Type another number:");
		y = myObj.nextInt(); // Read user input
		sub = x - y; // Calculate the sum of x + y
		System.out.println("Difference of the integer:"+sub);
	}

}
