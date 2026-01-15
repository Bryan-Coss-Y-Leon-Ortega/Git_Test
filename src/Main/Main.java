package Main;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		boolean flag = false;
		int option = 0;
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Welcome to the practice page, YOu will be given a menu for functions to practice.");
		
		while(flag != true) {
			System.out.println("Please choose one of the following options");
			menu();
			
			option = scan.nextInt();
			
			switch (option) {
			
			case 1:
				System.out.println("Hello world");
				break;
				
			case 2:
				scan.nextLine();
				System.out.println("Please print message:");
				String message = scan.nextLine();
				System.out.println(message);
				break;
			
			case 3:
				scan.nextLine();
				System.out.println("Please enter the first number");
				int a = scan.nextInt();
				System.out.println("Please enter the second number");
				int b = scan.nextInt();
				System.out.println(a+b);
				break;
			
			case 4:
				scan.nextLine();
				System.out.println("Please enter a number");
				int bin = scan.nextInt();
				System.out.println(integerToBinary(bin));
				break;
				
			case 5:
				scan.nextLine();
				System.out.println("Please print a string to reverse.");
				String reverse = scan.nextLine();
				System.out.println(reverseString(reverse));
				//reverseString(reverse);
				break;
				
			case 6:
				scan.nextLine();
				System.out.println("Please enter the complex numbers as a + bi");
				String complex1 = scan.nextLine();
				String complex2 = scan.nextLine();
				addComplexNumbers(complex1, complex2);
				break;
			
			case 7:
				scan.nextLine();
				System.out.println("Please enter number for factorial");
				int fact = scan.nextInt();
				System.out.println(factorial(fact));
				factorial(fact);
				break;
				
			case 99:
				flag = true;
				System.out.println("Goodbye!");
				break;
			
			default:
				System.out.println("Not a valid input, please try again");
				break;
			}			
			
		}
		scan.close();
	}

	

	public static int factorial(int fact) {
		if(fact == 1) {
			return 1;
		}else {
			return fact * factorial(fact-1);
		}
	}



	private static void menu() {
		// TODO Auto-generated method stub
		
		System.out.println(
				  "1. Print Hello World\n"
				+ "2. Print your own message\n"
				+ "3. Add 2 different numbers\n"
				+ "4. Convert digit to binary\n"
				+ "5. Reverse a string\n"
				+ "6. Add Complex Numbers\n"
				+ "7. Factorial equation\n"
				+ "99. To Quit");
	}
	
	public static String reverseString(String string) {
	
		String temp ="";
		
		for(int i = string.length() - 1; i >= 0; i--) {
			temp = temp + string.charAt(i);
			
		}
		return temp;
	}
	
	
	public static String integerToBinary(int number) {
		
		String bin = "";
		
		int temp = number;
		
		while(temp > 0) {
			if(temp %2 == 0) {
				bin += "0";
				temp = temp/2;
			}else {
				bin += "1";
				temp -= 1;
			}
			
		}
		//System.out.println("I am here");
		//System.out.println(bin);
		return reverseString(bin);
		
	}
	
	
	/*
	 * # + #i
	 * # + #i
	 * 
	 * */
	private static String addComplexNumbers(String complex1, String complex2) {
		
		int a = trim1(complex1);
		int b = trim2(complex1);
		
		int x = trim1(complex2);
		int y = trim2(complex2);
		
		int num = a + x;
		int im = b + y;
		return (num + " + " + im + "i");
		
		
		
		
		
	}
	public static int trim1(String complex) {
		
		int marker = 0;
		int num = 0;
		String number = "";
		
		marker = complex.indexOf('+');
		
		number = number + complex.substring(0, marker);
		//System.out.println("Number 1: " + number);
		number = number.trim();
		
		num = Integer.parseInt(number);
		return num;
		
	}
	public static int trim2(String Complex) {
		
		//System.out.println("This is the number: " + Complex);
		
		
		int marker = 0;
		int num = 0;
		String number2 = "";;
		
		marker = Complex.indexOf('+');
		if(marker == 0) {
			return 0;
		}
		number2 = number2 + Complex.substring(marker + 1, Complex.length() - 1);
		//System.out.println("Number 2 after substring" + number2);
		if(number2.length() < 1) {
			return 1;
		}
		number2.trim();
		//System.out.println("Number 2: " + number2);
		number2 = number2.trim();
		
		
		if(number2.equals(" ")) {
			return 0;
		}

		num = Integer.parseInt(number2);

		return num;
	}

}
