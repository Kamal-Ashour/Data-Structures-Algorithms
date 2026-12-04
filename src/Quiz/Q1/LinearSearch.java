package Quiz.Q1;
/*
    Write a Java program that performs the following tasks:
    1. Create an integer array containing the following book IDs:
        12, 25, 8, 40, 17, 31 .
    2. Implement a Linear Search method to find the value 40.
    3. Display the position of the found element or a message if it does not exist.
    4. State the time complexity of Linear Search in the best and worst cases using comments in your code.
 */

public class LinearSearch {
    public static void main(String[] args) {
        int[] numbers = new int[6];
        numbers[0] = 12;
        numbers[1] = 25;
        numbers[2] = 8;
        numbers[3] = 40;
        numbers[4] = 17;
        numbers[5] = 31;

        LinearSearchM(numbers, 40);
    }

    public static void LinearSearchM(int[] arr, int target) {
        boolean isFound = false;
        for (int item = 0; item < arr.length; item++) {
            if (arr[item] == target) {
                isFound = true;
                if (isFound) {
                    System.out.println("Target :" + target + " Is Found " + "at index " + item);
                } else {
                    System.out.println("Target :" + target + " Is Not Found");
                }
                break;
            }
        }

    }
}
