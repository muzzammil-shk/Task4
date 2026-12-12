package array;

import java.util.Scanner;

public class Largest2Element {
	
	private static Scanner sc = new Scanner(System.in);
	public void acceptValue(int []y) {
		
		System.out.println("Enter Values in Array:-");
		for(int i = 0; i < y.length; i++) {
			y[i] = sc.nextInt();
		}
	}
	
	public void find2Largest(int []h) {
		int i = 0;
		int large = h[0];
		int secondLarge = h[0];
		while(i < h.length) {
			if(large < h[i]) {
				secondLarge = large;
				large = h[i];
			}
			else if(secondLarge < h[i] && h[i] != large) {
				secondLarge = h[i];
			}
			i++;
		}
		System.out.println("Largest Element:- "+large);
		System.out.println("Second Largest Element:- "+secondLarge);
	}
}
