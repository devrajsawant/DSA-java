package Arrays;

import java.util.*;

public class arrayProblems {
    public static void main(String[] Args) {

        int[] arr = { 1, 2, 3, 2, 1 };

        // ---------------------------------------------
        // Q1. find average of all the elements in array
        // int sum = 0;
        // for(int i = 0; i < arr.length; i++){
        // sum += arr[i];
        // }
        // System.out.println("the average is" + sum/arr.length);

        // ---------------------------------------------
        // Q2. Multiply each elem of array by 10
        // for(int i = 0; i < arr.length; i++){
        // arr[i] = arr[i]*10;
        // }
        // for(int i = 0; i < arr.length; i++){
        // System.out.print(arr[i] + " ");
        // }

        // ---------------------------------------------
        // Q3. search elem in linear way
        // int searchElem = 23;
        // boolean isFound = false;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] == searchElem) {
        // isFound = true;
        // System.out.println("the element " + searchElem + " is at index : " + i);
        // break;
        // }
        // }
        // if (!isFound) {
        // System.out.println("the element " + searchElem + " is not in the array");
        // }

        // ---------------------------------------------
        // Q4. find maximum element in the array
        // int maxElem = arr[0];
        // for (int i = 0; i < arr.length; i++) {
        // if (maxElem < arr[i]) {
        // maxElem = arr[i];
        // }
        // }
        // System.out.println(maxElem);

        // ---------------------------------------------
        // Q5. find first unsorted element in the array
        // boolean isSorted = true;
        // for (int i = 0; i < arr.length-1; i++) {
        // if (arr[i] > arr[i + 1]) {
        // isSorted = false;
        // System.out.println(arr[i] + " is unsorted element");
        // break;
        // }
        // }
        // if(isSorted){
        // System.out.println("Array is sorted");
        // }

        // ---------------------------------------------
        // Q6. reverse an Array - 2 pointer approach
        // int a = 0;
        // int b = arr.length-1;
        // while(a <= b){
        // int temp = arr[a];
        // arr[a] = arr[b];
        // arr[b] = temp;

        // a++;
        // b--;
        // }
        // for(int i = 0; i < arr.length; i++){
        // System.out.print(arr[i] + " ");
        // }

        // ---------------------------------------------
        // Q7. Right shift elem by 1 position -> [1,2,3,4] => [4,1,2,3]
        // int lastVal = arr[arr.length - 1];
        // for (int i = arr.length - 1; i > 0; i--) {
        // arr[i] = arr[i - 1];
        // }
        // arr[0] = lastVal;
        // // printing
        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i] + " ");
        // }
        // System.out.println();

        // ---------------------------------------------
        // Q8. print extreme values in alternate manner -> [1,2,3,4,5] => [1,5,2,4,3]-
        // use 2 pointer
        // int a = 0;
        // int b = arr.length-1;
        // while(a <= b){
        // System.out.print(arr[a] + " ");
        // System.out.print(arr[b] + " ");
        // a++;
        // b--;
        // }

        // ---------------------------------------------
        // Q9. Identify highest and lowest frequency
        // HashMap<Integer, Integer> frequency = new HashMap<>();
        // for (int num : arr) {
        // frequency.put(num, frequency.getOrDefault(num, 0) + 1); // if num is present
        // increase its value else create
        // // new num if not present
        // }

        // int highestFreq = Integer.MIN_VALUE;
        // int highestNum = -1;
        // for (int key : frequency.keySet()) {
        // int currKey = key;
        // int currFreq = frequency.get(key);
        // if (currFreq > highestFreq) {
        // highestFreq = currFreq;
        // highestNum = currKey;
        // }
        // }

        // int LowestFreq = Integer.MAX_VALUE;
        // int lowestNum = -1;
        // for (int key : frequency.keySet()) {
        // int currKey = key;
        // int currFreq = frequency.get(key);
        // if (currFreq < LowestFreq) {
        // LowestFreq = currFreq;
        // lowestNum = currKey;
        // }
        // }

        // System.out.println("Highest frequency is " + highestFreq + " and it is for
        // number " + highestNum);
        // System.out.println("Lowest frequency is " + LowestFreq + " and it is for
        // number " + lowestNum);

        // ---------------------------------------------
        // Q10. sort array of 0s n 1s - using 2 pointer method
        // int a = 0;
        // int b = arr.length-1;
        // while(a<b){
        // //swap
        // if(arr[a] == 1 && arr[b] == 0){
        // int temp = arr[a];
        // arr[a] = arr[b];
        // arr[b] = temp;
        // }
        // if(arr[a] == 0){
        // a++;
        // }
        // if(arr[b] == 1){
        // b--;
        // }
        // }
        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i] + " ");
        // }
        // System.out.println();

        // ---------------------------------------------
        // Q11. find unique element in the array - every elem is repeating twice
        // int xorSum = 0;
        // for(int n : arr){
        // xorSum = xorSum ^ n;
        // }
        // System.out.println(xorSum);

        // ---------------------------------------------
        // Q12. two sum - get 2 number from array who's sum should be equal to the
        // target
        // int target = 10;
        // for(int i = 0; i < arr.length-1; i++){
        // for(int j = i+1; j < arr.length; j++){
        // if(arr[i] + arr[j] == target){
        // System.out.print(arr[i] + " ");
        // System.out.println(arr[j] + " is the pair whose sum is " + target);
        // break;
        // }
        // }
        // }

        // ---------------------------------------------
        // Q13. three sum - get 3 number from array who's sum should be equal to the
        // target
        // int target = 10;
        // for (int i = 0; i < arr.length - 2; i++) {
        // for (int j = i + 1; j < arr.length - 1; j++) {
        // for (int k = i + j + 1; k < arr.length; k++) {
        // if (arr[i] + arr[j] + arr[k] == target) {
        // System.out.print(arr[i] + " ");
        // System.out.print(arr[k] + " ");
        // System.out.println(arr[j] + " is the pair whose sum is " + target);
        // break;
        // }
        // }

        // }
        // }

        // ---------------------------------------------
        // Q13. remove duplicate from sorted array and return the new length of the
        // array
        // approach - 2 pointer
        // int i = 0;
        // int j = 1;
        // int n = arr.length;
        // while(j<n){
        // if(arr[i]==arr[j]){
        // j++;
        // }
        // if(arr[i]!=arr[j]){
        // i++;
        // arr[i] = arr[j];
        // j++;
        // }
        // }
        // System.out.println(i+1);

        // ---------------------------------------------
        // Q14. find first repeating element in array
        // HashMap<Integer, Integer> hm = new HashMap<>();
        // for(int num: arr){
        // hm.put(num,hm.getOrDefault(num, 0)+1);
        // }
        // for(int i : arr){
        // if(hm.get(i)>1){
        // System.out.println(arr[i]);
        // break;
        // }
        // }

        // ---------------------------------------------
        // Q15. find pivot index - a element in array who's left side sum is equal to
        // right side elem sum
        // int s = arr.length;
        // int leftSum[] = new int[s];
        // int rightSum[] = new int[s];

        // leftSum[0] = arr[0];
        // rightSum[s - 1] = arr[s - 1];

        // for (int i = 1; i < s; i++) {
        // leftSum[i] = (arr[i - 1] + arr[i]);
        // }
        // for (int i = s - 2; i > 0; i--) {
        // rightSum[i] = (arr[i + 1] + arr[i]);
        // }
        // for (int j = 0; j < s; j++) {
        // if (leftSum[j] == rightSum[j]) {
        // System.out.print(j);
        // }
        // }
        // System.out.println();

        // ---------------------------------------------
        // source -
        // https://www.youtube.com/watch?v=GS-7B21Ouh8&list=PLDzeHZWIZsTqNW1gvXXAicBgku9uPZeOC&index=32
        // Q16. Find Missing element from sorted Array
        // int n = arr.length;
        // for(int i = 0 ; i < n ; i ++){
        // int val = Math.abs(arr[i]);
        // int pos = val-1;

        // if(arr[pos] > 0){
        // arr[pos] = -arr[pos];
        // }
        // }
        // for(int i = 0 ; i < n ; i++){
        // if(arr[i]>0){
        // System.out.print(i+1 + " ");
        // }
        // }
        // System.out.println();

    }
}
