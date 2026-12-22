java chapter 2

comment
if statement
division and remainder
innermost set of parentheses 

2.8
System.out.print("enter an interger")
int a = b * c;
// this program performs a simple payroll

2.9
false
false
division
2-. is valid

2.10
10
5
5,1
6 == 5

2.11
false
false
false
false

2.12
a, b, d is correct

2.13
5+2*4
8+5 =13
b. 5*2+4
10+4=14

2.14
public class Numbers{
  public sttic void main(String[] args){
  System.out.println(1,2,3,4);
  }

}

public class Numbers{
  public sttic void main(String[] args){
  System.out.print("1 ");
  System.out.print("2 ");
  System.out.print("3 ");
  System.out.print("4 ");
  }

}
public class Numbers{
  public sttic void main(String[] args){
  System.out.printf(%d%n 1,2,3,4);
  }

}

2.15
import java util.Scanner;
public class Numbers{
  public sttic void main(String[] args){
  Scanner input = new Scanner(System.in);
  System.out.print("enter first number")
  int number1 = input.nextInt();
  System.out.print("enter second number")
  int number2 = input.nextInt();
  
  int square1 = number1 * number2;
  int square2 = number1 * number2;
  
  int sum = square1 + square2;
  int difference = square1 - square2;
  
  System.out.println("sqaure " + square1, square2);
  System.out.println("sum");
  System.out.println("difference");
  }

}

2.16
import java util.Scanner;
public class Numbers{
  public sttic void main(String[] args){
  Scanner input = new Scanner(System.in);
  System.out.print("enter first number")
  int number = input.nextInt()
  
  int square = number * number
  
  if (number > 100){
    System.out.print("number is greater");
} else if (number == 100){
    System.out.print("number is equal to");
} else {
    System.out.print("number is less than");
}

if (square > 100){
    System.out.print("square is greater");
} else if (square == 100){
    System.out.print("square is equal to");
} else {
    System.out.print("square is less than");
}
}
}


2.17
import java.util.Scanner;

public class SmallestSumLargest {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        System.out.print("Enter third number: ");
        int num3 = input.nextInt();

        int sum = num1 + num2 + num3 ;
        int average = sum / 3;
        int product = num1 * num2 * num3 ;

        int smallest = num1;
        int largest = num1;

        if (num2 < smallest) {
            smallest = num2;
        }

        if (num3 < smallest) {
            smallest = num3;
        }

        if (num2 > largest) {
            largest = num2;
        }

        if (num3 > largest) {
            largest = num3;
        }

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Product: " + product);
        System.out.println("Smallest: " + smallest);
        System.out.println("Largest: " + largest);
    }
}

2.18
System.out.print("*********");
System.out.print("*       *");
System.out.print("*       *");
System.out.print("*       *");
System.out.print("*       *");
System.out.print("*       *");
System.out.print("*       *");
System.out.print("*       *");
System.out.print("*********");

System.out.print("    ***   ");
System.out.print("   *   *  ");
System.out.print("  *     * ");
System.out.print("  *     * ");
System.out.print("  *     * ");
System.out.print("  *     * ");
System.out.print("  *     * ");
System.out.print("   *   *  ");
System.out.print("    ***   ");

System.out.print("     *    ");
System.out.print("    ***   ");
System.out.print("   *****   ");
System.out.print("     *    ");
System.out.print("     *    ");
System.out.print("     *    ");
System.out.print("     *    ");
System.out.print("     *    ");
System.out.print("     *    ");

System.out.print("     *   ");
System.out.print("    * *  ");
System.out.print("   *   * ");
System.out.print("  *     * ");
System.out.print(" *       * ");
System.out.print("  *     * ");
System.out.print("   *   * ");
System.out.print("    * *   ");
System.out.print("     *    ");


2.19// output
****
******
*******
******
****
2.20
//output
*
***
*****
****
**
2.21
***************
2.22
****
*********
**
2.23
System.out.print("     *    ");
System.out.print("    ***    ");
System.out.print("   *****    ");
System.out.print("    ***    ");
System.out.print("     *    ");

2.24
import java.util.Scanner;

public class SmallestLargest {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        System.out.print("Enter third number: ");
        int num3 = input.nextInt();
        
        System.out.print("Enter fourth number: ");
        int num4 = input.nextInt();
        
        System.out.print("Enter fifth number: ");
        int num5 = input.nextInt();

        

        int smallest = num1;
        int largest = num1;

        if (num2 < smallest) {
            smallest = num2;
        }

        if (num3 < smallest) {
            smallest = num3;
        }
        if (num4 < smallest) {
        }
        if (num5 < smallest) {
        }
        
        if (num2 > largest) {
            largest = num2;
        }
        if (num3 > largest) {
            largest = num3;
        }
        if (num4 > largest) {
            largest = num3;
        }
        if (num5 > largest) {
            largest = num3;
        }


        System.out.println("Smallest: " + smallest);
        System.out.println("Largest: " + largest);
    }
}

2.25
import java.util.Scanner;

public class divisibly {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int number = input.nextInt();
        
    int number = 0;
    
    if ( number % 3 == 0){
    System.out.print("it is dvisibly ");
    } else {
    System.out.print("it is not divisibly ");
    } 
  }
}

2.26
import java.util.Scanner;
public class Multiply{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();
        
        int number1 = 0;
        int number2 = 0;
        
    if ((number1 * 3) % (number2 * 2) == 0 && (num2 * 2) != 0){
    System.out.print("it is multiple  ");
    } else {
    System.out.print("it is not multiple ");
    }
  }
}


2.27
public class Multiply{
    public static void main(String[] args) {
    
System.out.print("********");
System.out.print(" ********");
System.out.print("********");
System.out.print(" ********");
System.out.print("********");
System.out.print(" ********");
System.out.print("********");
System.out.print(" ********");
}
}
