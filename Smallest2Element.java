package array;

import java.util.Scanner;

public class Smallest2Element {
	private static Scanner sc = new Scanner(System.in);
	public void acceptValue(int []y) {
		
		System.out.println("Enter Values in Array:-");
		for(int i = 0; i < y.length; i++) {
			y[i] = sc.nextInt();
		}
	}
	
	public void find2Smallest(int []h) {
		int i = 0;
		int small = h[0];
		int secondSmall = h[0];
		
		if(h[0] < h[1]) {
	        small = h[0];
	        secondSmall = h[1];
	    }
	    else {
	        small = h[1];
	        secondSmall = h[0];
	    }
		i = 2;
		
		while(i < h.length) {
			if(small > h[i]) {
				secondSmall = small;
				small = h[i];
			}
			else if(secondSmall > h[i] && h[i] != small) {
				secondSmall = h[i];
			}
			i++;
		}
		System.out.println("Smallest Element:- "+small);
		System.out.println("Second Smallest Element:- "+secondSmall);
	}
}
