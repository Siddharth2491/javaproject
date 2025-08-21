import java.util.Scanner;

public class Practice7 {

	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//For loop
		
		for(int i=1;i<=10;i++) {
			System.out.println(5+"x"+i+"="+5*i);
			
			}
		
		
		for(char c = 'a'; c <= 'z'; c++) {
			
			System.out.println(c + " ");
		}
		
		// ASCII values for 'a' to 'z'
		
		for (int i = 65; i <= 90; i++) { 
            System.out.print((char) i + " ");
        }
		
		System.out.println("\n");
		
		
		//print numbers from 1to 50 in single line
		for(int i=1;i<=50;i++) {
			System.out.print(i + " ");
			
			}
		
		//print even and odd numbers from 1 to 100
		
		//for even and odd
		for(int j=1;j<=100;j++) {
			if (j%2==0) {
			System.out.println(j + " is even");
			}else {
				System.out.println(j + " is odd");
			}
		}
		//sum of all even and odd  number from 1 to 100
		
		 int evenSum = 0;
	     int oddSum = 0;
		for (int s = 1; s <= 100; s++) {
            if (s % 2 == 0) {
                evenSum += s;
            } else {
                oddSum += s;
            }
        }
		
		  System.out.println("Sum of even numbers: " + evenSum);
	      System.out.println("Sum of odd numbers: " + oddSum);
		
	      
	      
	      for(int i=50;i>=1;i--) {
	    	  System.out.println(i+"");
	      }
	      
	      //find the sum of all natural number from  100 to 1
	      int sum = 0;
	      for(int i=100;i>=1;i--) {
	    	  sum += i;
	    	  
	      }
	      System.out.println("Sum of natural numbers from 100 to 1: " + sum);
	      
	      
	      //find the squares of all even numbers starting from 20 go till  2
	      
	      for (int i = 20; i >= 2; i -= 2) {
	            int square = i * i;
	            System.out.println("Square of " + i + " is: " + square);
	        }
	      
	      
	    /*  
	      Menu-Driven Program
	      Create a Java program using a do-while loop that:
	      Displays a menu:
	      Add two numbers
	      Subtract two numbers
	      Exit
	      Takes user input and performs the chosen operation.
	      */
	      
	      Scanner scanner = new Scanner(System.in);
	        int choice;
	        
	        do {
	            System.out.println("\n==== Menu ====");
	            System.out.println("1. Add two numbers");
	            System.out.println("2. Subtract two numbers");
	            System.out.println("3. Exit");
	            System.out.print("Enter your choice (1-3): ");
	            
	            choice = scanner.nextInt();
	            
	  
	            if (choice == 1) {
	                System.out.print("Enter first number: ");
	                int num1 = scanner.nextInt();
	                System.out.print("Enter second number: ");
	                int num2 = scanner.nextInt();
	                System.out.println("Result: " + (num1 + num2));
	            } else if (choice == 2) {
	                System.out.print("Enter first number: ");
	                int num1 = scanner.nextInt();
	                System.out.print("Enter second number: ");
	                int num2 = scanner.nextInt();
	                System.out.println("Result: " + (num1 - num2));
	            } else if (choice == 3) {
	                System.out.println("Exiting program. Goodbye!");
	            } else {
	                System.out.println("Invalid choice. Please try again.");
	            }

	        } while (choice != 3);  

	        scanner.close();
	      
	      
	      
	      
	      
	      
	}

}
