/*
 * 
 * student name: Mazharul Islam
 * student id: 115729
 *  Asks user for two integers and shows all numbers between them.
 */

import java.util.Scanner; // this tool lets us read what the user types

public class askFromUser {
  public static void main(String[] args) {
    Scanner keyboardInput = new Scanner(System.in); // prepare to read keyboard

    System.out.print("Enter first integer: ");
    int firstNumber = keyboardInput.nextInt(); // read first number

    System.out.print("Enter second integer: ");
    int secondNumber = keyboardInput.nextInt(); // read second number

    // We send the two numbers to a helper method
    displayNumbersBetween(firstNumber, secondNumber);

    keyboardInput.close(); // tidy up
  }

  // This helper method receives the two numbers and shows them
  public static void displayNumbersBetween(int num1, int num2) {
    // Strategy: always show from smaller to bigger number
    int lowerBound = Math.min(num1, num2);
    int upperBound = Math.max(num1, num2);

    System.out.print("Numbers between them: ");

    for (int currentNumber = lowerBound; currentNumber <= upperBound; currentNumber++) {
      System.out.print(currentNumber + " ");
    }

    System.out.println(); // new line at the end
  }
}