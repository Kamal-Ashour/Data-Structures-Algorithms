package Chapter_7.Sort.InsertionSort;

public class InsertionSort {

    private static void insertionSort(int[] numbers) {
        int length = numbers.length;
        for (int i = 1; i < length; i++) {
            int key = numbers[i];
            int j = i - 1;
            while (j >= 0 && numbers[j] > key) {
                numbers[j + 1] = numbers[j];
                j--;
            }
            numbers[j+1] = key;
        }
    }


    private static void ptintArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + "-");
        }
        System.out.println("");
    }

    public static void main(String[] args) {
        int[] numbers = {5, 6, 1, 3};
        System.out.println("Original Data ...");
        ptintArray(numbers);
        insertionSort(numbers);
        System.out.println("Sorted Data ...");
        ptintArray(numbers);
    }

}
