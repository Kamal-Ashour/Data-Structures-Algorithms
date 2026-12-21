package Chapter_7.Sort.BubbleSort;

public class BubbleSort {
    public static void bubbleSort(int[] array){
        int sortLength = array.length;
        for (int i = 0; i < sortLength-1; i++) {
            for (int j = 0; j < sortLength-i-1; j++) {
                if (array[j] >  array[j+1] ) {
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
    }
    private static void printArray(int[] array){
        for (int i = 0; i < array.length ; i++) {
            System.out.print(array[i] + "-");
        }
        System.out.println("");
    }

    public static void main(String[] args) {
        int[] numbers= {5,6,1,3};
        System.out.println("Original Data ...");
        printArray(numbers);
        bubbleSort(numbers);
        System.out.println("Sorted Data ...");
        printArray(numbers);
    }
}
