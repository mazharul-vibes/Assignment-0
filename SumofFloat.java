/*
 * filename: SumOfFloats.java
 * student name: [TYPE YOUR FULL NAME HERE]
 * student identity number: [TYPE YOUR STUDENT ID HERE]
 * purpose: Reads up to 10 float numbers from user (stops at -1.0) and shows their sum.
 * date: 5 March 2026
 */

import java.util.Scanner;

public class SumofFloat {
  // Constant (all CAPITAL letters) - declared at the top before any variables
  public static final int MAX_ARRAY_SIZE = 10;

  public static void main(String[] args) {
    float[] valueArray = new float[MAX_ARRAY_SIZE]; // array to store numbers

    Scanner inputScanner = new Scanner(System.in);

    int numberOfValues = fillValueArray(valueArray, inputScanner);

    float sumOfValues = calculateSum(valueArray, numberOfValues);

    System.out.println("The sum of all entered values is: " + sumOfValues);

    inputScanner.close();
  }

  // This method fills the array and returns how many numbers were added
  public static int fillValueArray(float[] arr, Scanner scanner) {
    int currentCount = 0;
    boolean stillEntering = true;

    while (currentCount < MAX_ARRAY_SIZE && stillEntering) {
      System.out.print("Enter a float value (-1.0 to stop): ");
      float enteredValue = scanner.nextFloat();

      if (enteredValue == -1.0f) {
        stillEntering = false;
      } else {
        arr[currentCount] = enteredValue;
        currentCount++;
      }
    }
    return currentCount;
  }

  // This method adds up the numbers
  public static float calculateSum(float[] arr, int count) {
    float runningTotal = 0.0f;

    for (int index = 0; index < count; index++) {
      runningTotal += arr[index];
    }

    return runningTotal;
  }
}