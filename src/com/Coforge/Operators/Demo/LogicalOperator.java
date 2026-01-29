package com.Coforge.Operators.Demo;

public class LogicalOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a = 10, b = 20, c = 20 , d = 0;
		
		System.out.println("Value of a = "+ a);
		System.out.println("Value of b = "+ b);
		System.out.println("Value of c = "+ c);
		System.out.println("Value of d = "+ d);
		
		//using logical AND to verify 
		//two conditions
		if((a < b) && (b == c)) {
			d = a + b + c;
			System.out.println("The sum is: "+d);
		} else {
			System.out.println("False Conditions");
		}
		
		if((a < b) || (b == c)) {
			d = a + b + c;
			System.out.println("The sum is: "+d);
		} else {
			System.out.println("False Conditions");
		}
		

	}

}
