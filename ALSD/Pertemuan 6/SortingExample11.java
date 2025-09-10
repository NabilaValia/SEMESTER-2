import java.util.Arrays;

public class SortingExample11 {
   
    public static void bubbleSort(int[] arr, boolean ascending) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if ((ascending && arr[j] > arr[j + 1]) || (!ascending && arr[j] < arr[j + 1])) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void selectionSort(int[] arr, boolean ascending) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int extremeIdx = i;
            for (int j = i + 1; j < n; j++) {
                if ((ascending && arr[j] < arr[extremeIdx]) || (!ascending && arr[j] > arr[extremeIdx])) {
                    extremeIdx = j;
                }
            }
            int temp = arr[extremeIdx];
            arr[extremeIdx] = arr[i];
            arr[i] = temp;
        }
    }

    public static void insertionSort(int[] arr, boolean ascending) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && ((ascending && arr[j] > key) || (!ascending && arr[j] < key))) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] data = {23, 35, 7, 14, 67};

        int[] bubbleArr = data.clone();
        bubbleSort(bubbleArr, true);
        System.out.println("Bubble Sort Ascending: " + Arrays.toString(bubbleArr));
        bubbleSort(bubbleArr, false);
        System.out.println("Bubble Sort Descending: " + Arrays.toString(bubbleArr));

        int[] selectionArr = data.clone();
        selectionSort(selectionArr, true);
        System.out.println("Selection Sort Ascending: " + Arrays.toString(selectionArr));
        selectionSort(selectionArr, false);
        System.out.println("Selection Sort Descending: " + Arrays.toString(selectionArr));

        int[] insertionArr = data.clone();
        insertionSort(insertionArr, true);
        System.out.println("Insertion Sort Ascending: " + Arrays.toString(insertionArr));
        insertionSort(insertionArr, false);
        System.out.println("Insertion Sort Descending: " + Arrays.toString(insertionArr));
    }
}
