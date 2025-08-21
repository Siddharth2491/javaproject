
public class Lab_basic {

	public static void main(String[] args) {

		//Q1  1. Primitive Type Conversion  
		//  Write a Java program that declares variables of all primitive data types and prints their values after assigning and typecasting between them (e.g., int to byte, float to int, etc.).

		//Solution
		byte b = 125;
        short s = 14560;
        int i = 574846;
        long l = 113489L;
        float f = 16.5f;
        double d = 245.456;
        char c = 'S';
        boolean B = true;

   
        System.out.println("Question 1 Output:");
        System.out.println("\n");
        System.out.println("Original Values:");
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + B );

        // Typecasting between types
        System.out.println("\nTypecasting Example:");

        // int to byte 
        byte Sid = (byte) i;
        System.out.println("int to byte: " + Sid); 

        // float to int 
        int Flt = (int) f;
        System.out.println("float to int: " + Flt); 
		
		
        
        //Q2  String Concatenation  
        // Write a Java program that declares three String variables (firstName, lastName, and city) and prints a full sentence using string concatenation, e.g., "John Doe lives in New York."
        //Solution
        
        String firstName = "John";
        String lastName = "Doe";
        String city = "New York";
        
        System.out.println("\n");
        System.out.println("Question 2 Output:");
        System.out.println(firstName + " " + lastName + " lives in " + city + ".");
        
        
        //Q3
        //Solution
        
      
        
        
        
        //Q4 Arithmetic Operations  
        //Write a Java program to declare and initialize two int, one float, and one double variable. Perform and print the results of basic arithmetic operations (+, -, *, /) between different primitive types.
        //Solution
        
        int x = 12;
        int y = 4;
        float z = 4.5f;
        double D = 2.0;

        
        System.out.println("\n");
        System.out.println("Question 4 Output:");
        System.out.println("int + int: " + (x + y));
        System.out.println("int - int: " + (x - y));
        System.out.println("int * int: " + (x * y));
        System.out.println("int / int: " + (x / y));

        System.out.println("int + float: " + (x + z));
        System.out.println("int - float: " + (x - z));
        System.out.println("int * float: " + (x * z));
        System.out.println("int / float: " + (x / z));

        System.out.println("float + double: " + (z + D));
        System.out.println("float - double: " + (z - D));
        System.out.println("float * double: " + (z * D));
        System.out.println("float / double: " + (z / D));
        
        
        
        
        //Q5  String Methods Usage  
        //Write a Java program that declares a string containing a sentence. Use methods like length(), toUpperCase(), toLowerCase(), replace(), and charAt() to print results.

        //Solution
        
        String add = "Java is a Programming Language ";

        System.out.println("\n");
        System.out.println("Question 5 Output:");
        System.out.println("Length: " + add.length());
        System.out.println("Uppercase: " + add.toUpperCase());
        System.out.println("Lowercase: " + add.toLowerCase());
        System.out.println("Replace: " + add.replace("Programming", "Coding"));
        System.out.println("Char at 5: " + add.charAt(10));
        
        
        //Q6  Arithmetic and Assignment Operators  
        // Write a Java program to demonstrate the use of arithmetic (+, -, *, /, %) and assignment (=, +=, -=) operators using int and double variables. Print the result of each operation.

        //Solution
        
        
        int m = 16, n = 5;
        double h = 7.5, o = 2.5;

        System.out.println("\n");
        System.out.println("Question 6 Output:");
        System.out.println("m + n: " + (m + n));
        System.out.println("m - n: " + (m - n));
        System.out.println("m * n: " + (m * n));
        System.out.println("m / n: " + (m / n));
        System.out.println("m % n: " + (m % n));

        System.out.println("h + o: " + (h + o));
        System.out.println("h - o: " + (h - o));
        System.out.println("h * o: " + (h * o));
        System.out.println("h / o: " + (h / o));
        System.out.println("h % o: " + (h % o));

        m += 5;
        System.out.println("m += 5: " + m);
        m -= 3;
        System.out.println("m -= 3: " + m);

        l += 1.0;
        System.out.println("l += 1.0: " + l);
        l -= 0.5;
        System.out.println("l -= 0.5: " + l);
        
        
        
        //Q7 Relational Operators  
        //Write a Java program that compares two float and two char variables using all relational operators (==, !=, >, <, >=, <=) and prints the boolean results.


        //Solution
        
        float f1 = 8.5f, f2 = 4.3f;
        char c1 = 'S', c2 = 'K';

        System.out.println("\n");
        System.out.println("Question 7 Output:");
        System.out.println("f1 == f2: " + (f1 == f2));
        System.out.println("f1 != f2: " + (f1 != f2));
        System.out.println("f1 > f2: " + (f1 > f2));
        System.out.println("f1 < f2: " + (f1 < f2));
        System.out.println("f1 >= f2: " + (f1 >= f2));
        System.out.println("f1 <= f2: " + (f1 <= f2));

        System.out.println("c1 == c2: " + (c1 == c2));
        System.out.println("c1 != c2: " + (c1 != c2));
        System.out.println("c1 > c2: " + (c1 > c2));
        System.out.println("c1 < c2: " + (c1 < c2));
        System.out.println("c1 >= c2: " + (c1 >= c2));
        System.out.println("c1 <= c2: " + (c1 <= c2));
        
        
        
        //Q8  Logical Operators with Booleans  
        //Declare three boolean variables. Use logical operators (&&, ||, !) in different expressions and print the output of each expression.
        //Solution
        
        boolean b1 = true, b2 = false, b3 = true;

        System.out.println("\n");
        System.out.println("Question 8 Output:");
        System.out.println("b1 && b2: " + (b1 && b2));
        System.out.println("b1 || b2: " + (b1 || b2));
        System.out.println("!b1: " + (!b1));
        System.out.println("b1 && b3: " + (b1 && b3));
        System.out.println("b2 || b3: " + (b2 || b3));
        System.out.println("!(b1 && b3): " + (!(b1 && b3)));
        
	}

}
