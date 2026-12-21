package Chapter_7.Sort.SelectionSort;

public class SelectionSort {


    private static void selectionSort(int[] array) {
        int sortLength = array.length;
        for (int i = 0; i < sortLength - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < sortLength; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = array[i];
            array[i] = array[minIndex];
            array[minIndex] = temp;
        }
    }

    private static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + "-");
        }
        System.out.println("");
    }

    public static void main(String[] args) {
        int[] numbers = {5, 6, 1, 3};
        System.out.println("Original Data ...");
        printArray(numbers);
        selectionSort(numbers);
        System.out.println("Sorted Data ...");
        printArray(numbers);
    }
}
