package sorting;

public class selectionSort {
    public static void main(String[] args) {
        // in each iteration, find the minimum value and place it in its correct
        // position

        // EX. arr=[4,2,3,1];
        // start loop i = 0 = minIndex
        // arr[minIndex] = 4;
        // compare this with entire array - 2,3,1 -> use another loop to compare
        // arr[j]<arr[minIndex];
        // whichever is smaller we will switch minIndex to that
        // therefore minIndex = 1;
        // now swap the elem arr[i] with arr[minIndex]

        int arr[] = { 4, 2, 3, 1 };
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[minIndex] > arr[j]) {
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
