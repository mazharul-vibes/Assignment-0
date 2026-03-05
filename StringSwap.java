/*

 * student name: Mazharul Islam
 * student id: 115729
 *  Defines two String variables 'A' and '$' and swaps them.
 */

public class StringSwap {
  public static void main(String[] args) {
    // we need two variables.
    String First = "A";
    String Second = "$";
    String temporary = First;
    First = Second;
    Second = temporary;
    // before Swapping
    System.out.println("Before Swapping");
    System.out.println("StringOne = " + First);
    System.out.println("StringTwo = " + Second);

    // after Swapping
    System.out.println("After Swapping");
    System.out.println("StringOne = " + First);
    System.out.println("StringTwo = " + Second);
  }
}