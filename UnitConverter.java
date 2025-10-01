// Cemil Cenik
// 09.29.2025
// a program that accepts the number of inches from a user (integer), then 
// prints the equivalent amount of feet,yards, and cenimeters
// (decimal, formatted to 2 decimal places)
// The user will enter a input and the compter will divide it by 12 to get the 
// conversion to feet, yard and cenimeters. And print the anwser on a new line

import java.util.Scanner;

public class UnitConverter
{
	private static int inches;
	
	public UnitConverter()
	{
		inches = -1;
	}

	
	public static void main(String[] args)
	{
		print()
		
	}
	
	public static double inchesToFeet(int inches)
	{
		final double INCHES_IN_FEET = 12.0;
		double ft;
		ft = inches/INCHES_IN_FFET;
		return double ft;
	}
	public static double feetToYard(double ft)
	{
		final double FEET_TO_YARD = 3.0;
		double yd;
		yd = ft/FEET_TO_YARD;
		return double yd;
	}
	public static double inchesToCm(double ft)
	{
		final double INCHES_TO_CM = 2.54;
		double cm;
		cm = ft/INCHES_TO_CM;
		return double cm;
	}
	
	public static void userInput()
	{	
		Scanner keyboard = new Scanner(System.in);
		System.out.println("\n\n\n");
		System.out.println("Welcome to unit converter! This program " 
			+ "will take the number or inches and print the conversion to"
			+ " yards, centimeters, and feet./n");
		System.out.print("Please enter the nuber of inches you want to convert -> ");
		inches = keyboard.nextInt()	
	}
	
	public static void print()
	{
		System.out.printf("%d inches is equivilant to " 
		+ "%.2f feet, %.2 yards, and %.2f cemtimeters", userInput, ft, yd, cm);
	}
}
