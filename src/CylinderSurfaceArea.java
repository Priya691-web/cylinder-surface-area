

import java.util.Scanner;

public class CylinderSurfaceArea {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int r = scan.nextInt();
		int h = scan.nextInt();
		
		double surfaceArea = (2* 3.142 * r * (r+h));
		
		System.out.printf("%.4f",surfaceArea);

	}

}

