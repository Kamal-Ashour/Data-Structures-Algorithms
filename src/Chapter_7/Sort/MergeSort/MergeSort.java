package Chapter_7.Sort.MergeSort;

public class MergeSort {

    private static void mergeSort(int[] array) {
        int arrayLength = array.length;
        if (arrayLength <= 1) {
            return;
        }
        int mid = arrayLength / 2;
        int[] left = new int[mid];
        int[] right = new int[arrayLength - mid];
        System.arraycopy(array, 0, left, 0, mid);
        System.arraycopy(array, mid, right, 0, arrayLength - mid);
        mergeSort(left);
        mergeSort(right);
        merge(array,left,right);

    }

    public static void merge(int[] array, int[] left, int[] right) {
        int i = 0;// left
        int j = 0;// right
        int k = 0;// array
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                array[k] = left[i];
                k++;
                i++;
            } else {
                array[k] = right[j];
                k++;
                j++;
            }
        }
        while (i< left.length){
            array[k] = left[i];
            k++;
            i++;
        }
        while (j< right.length){
            array[k] = right[j];
            k++;
            j++;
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
        mergeSort(numbers);
        System.out.println("Sorted Data ...");
        printArray(numbers);
    }
}
