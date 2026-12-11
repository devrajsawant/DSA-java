package Arrays;

public class twodarrayProblems {
    public static void main(String[] args) {
        int arr[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        int ans[] = new int[3];
        // ---------------------------------------------------------
        // Q1. print row wise sum
        // int sum = 0;
        // for(int i = 0; i < arr.length; i ++){
        // for(int j = 0; j < arr[0].length; j++){
        // sum = sum + arr[i][j];
        // }
        // ans[i]=sum;
        // sum = 0;
        // }
        // for(int i = 0; i < ans.length; i++){
        // System.out.print(ans[i] + " ");
        // }

        // ---------------------------------------------------------
        // Q2. print column wise sum
        // int sum = 0;
        // for (int i = 0; i < arr[0].length; i++) {
        // for (int j = 0; j < arr.length; j++) {
        // sum = sum + arr[j][i];
        // }
        // ans[i] = sum;
        // sum = 0;
        // }
        // for (int i = 0; i < ans.length; i++) {
        // System.out.print(ans[i] + " ");
        // }

        // ---------------------------------------------------------
        // Q3. print element of array in wave
        // for (int i = 0; i < arr[0].length; i++) {
        // if (i % 2 == 0) {
        // for (int j = 0; j < arr.length; j++) {
        // System.out.print(arr[j][i] + " ");
        // }
        // } else {
        // for (int j = arr.length-1; j >= 0; j--) {
        // System.out.print(arr[j][i] + " ");
        // }
        // }
        // }
        // System.out.println();

        // ---------------------------------------------------------
        // Q4. Transpose an Array
        // int ansArr[][] = new int[3][3];
        // for(int i = 0; i<arr.length; i++){
        // for(int j = 0; j < arr[0].length; j++){
        // ansArr[j][i] = arr[i][j];
        // }
        // }
        // for(int i = 0; i<ansArr.length; i++){
        // for(int j = 0; j < ansArr[0].length; j++){
        // System.out.print(ansArr[i][j] + " ");
        // }
        // System.out.println();
        // }

        // ---------------------------------------------------------
        // Q5. rotate an array by 90 degree
        // APPROACH - transpose the original matrix and reverse the rows
        // for(int i=0; i < arr.length; i++){
        // for(int j = i+1; j < arr[0].length; j++){
        // int temp = arr[i][j];
        // arr[i][j] = arr[j][i];
        // arr[j][i] = temp;
        // }
        // }
        // for(int i = 0; i < arr[0].length; i++){
        // int a = 0;
        // int b = arr[0].length - 1;
        // while(a <= b){
        // int temp = arr[i][a];
        // arr[i][a] = arr[i][b];
        // arr[i][b] = temp;
        // a++;
        // b--;
        // }
        // }
        // for(int i = 0; i<arr.length; i++){
        // for(int j = 0; j < arr[0].length; j++){
        // System.out.print(arr[i][j] + " ");
        // }
        // System.out.println();
        // }

        // ---------------------------------------------------------
        // Q6. Spiral print the 2D array
        // 1 2 3
        // 4 5 6
        // 7 8 9

        // int a = arr.length;
        // int b = arr[0].length;

        // int SR = 0;
        // int ER = a - 1;
        // int SC = 0;
        // int EC = b - 1;

        // while (SR <= ER && SC <= EC) {
        // for (int i = SC; i <= EC; i++) {
        // System.out.print(arr[SR][i] + " ");
        // }
        // SR++;
        // for (int i = SR; i <= ER; i++) {
        // System.out.print(arr[i][EC] + " ");
        // }
        // EC--;
        // for (int i = EC; i >= SC; i--) {
        // System.out.print(arr[ER][i] + " ");
        // }
        // ER--;
        // for (int i = ER; i >= SR; i--) {
        // System.out.print(arr[i][SC] + " ");
        // }
        // SC++;
        // }

    }
}