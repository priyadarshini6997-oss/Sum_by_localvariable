package com.index;

public class Localvarsum {
	
	void sum() {
		int x = 10;               //local variable
		int y = 20;               //local variable
		int add = x+y;            //sum of two local variables
		System.out.println(add);
	}

	public static void main(String[] args) {
		Localvarsum s1 = new Localvarsum();
		s1.sum();

	}

}
