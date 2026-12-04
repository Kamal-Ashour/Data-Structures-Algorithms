package Quiz.Q2;

public class SingleDimensionalArrays {

    public static void main(String[] args) {
        int[] numbers = {85, 90, 72, 95, 80};
        int total = 0;
        System.out.println("---------- Student Scores -----------");
        display(numbers);
        total = calculateTotal(numbers);
        double average = calculateAverage(total, numbers.length);
        System.out.println("\nTotal Scores: " + total);
        System.out.println("Average Scores: " + average);
    }

    public static void display(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("Student " + (i + 1) + " = " + array[i]);
        }
    }

    public static int calculateTotal(int[] array) {
        int total = 0;
        for (int i = 0; i < array.length; i++) {
            total += array[i];
        }
        return total;
    }

    public static double calculateAverage(int total, int size) {
        return (double) total / size;
    }
}
