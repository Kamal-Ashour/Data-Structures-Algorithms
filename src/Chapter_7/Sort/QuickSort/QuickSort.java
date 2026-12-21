package Chapter_7.Sort.QuickSort;

public class QuickSort {

    private static void quickSort(int[] array, int low, int high) {
        if (low < high) {
            int pi = partition(array , low ,high);
            quickSort(array, 0, pi-1);
            quickSort(array, pi+1, high);
        }
    }

    private static int partition(int[] array, int low, int high) {
        int pivot=array[high];
        int i = low-1;
        for (int j = low; j < high; j++) {
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        int temp = array[i+1];
        array[i+1] = array[high];
        array[high] = temp;
    return i+1;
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
        quickSort(numbers,0,numbers.length-1);
        System.out.println("Sorted Data ...");
        printArray(numbers);
    }
}
