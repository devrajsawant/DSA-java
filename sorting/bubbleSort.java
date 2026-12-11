package sorting;

public class bubbleSort {
    public static void main(String[] args) {

        // in each iteration, it will sort 1 element at a time
        // therefore it takes n iteration to sort an Array, where n is number of
        // unsorted elements in Array

        // APPROACH - in each round, compare neighbor elements and swap it based on
        // sorting level

        int arr[] = { 4, 2, 3, 1 };

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
