package searching;

public class binarySearchProblems {
    // BINARY SEARCH
    // static int binarySearch(int arr[], int s, int e, int target) {
    // while (s <= e) {
    // int mid = s + (e - s) / 2;
    // if (arr[mid] == target) {
    // return mid;
    // } else if (arr[mid] <= target) {
    // s = mid + 1;
    // } else {
    // e = mid - 1;
    // }
    // }
    // return -1;
    // }

    // ----------------------------------------------------------------------------------------------------------------------
    // Q. Book allocation problem function to find if the mid is valid answer or not
    // static boolean isValidAns(int arr[], int target, int maxPages) {
    // int studentCount = 1;
    // int pagesCount = 0;
    // for (int i = 0; i < arr.length; i++) {
    // if (pagesCount + arr[i] <= maxPages) {
    // pagesCount = pagesCount + arr[i];
    // } else {
    // studentCount++;
    // if (studentCount > target || arr[i] > maxPages) {
    // return false;
    // } else {
    // pagesCount = 0;
    // pagesCount = pagesCount + arr[i];
    // }
    // }
    // }
    // return true;
    // }

    // ----------------------------------------------------------------------------------------------------------------------
    // Q8. isValidAns - painters Partition Problem
    // static boolean isValidAnsPPP(int arr[], int painter, int mid) {
    // //// mid is maximum number of boards a painter can paint
    // int painterCount = 1;
    // int paintedLength = 0;

    // for (int i = 0; i < arr.length; i++) {
    // if (paintedLength + arr[i] <= mid) {
    // paintedLength += arr[i];
    // } else {
    // painterCount++;
    // paintedLength = 0;
    // if (painterCount > painter || arr[i] > mid) {
    // return false;
    // } else {
    // paintedLength += arr[i];
    // }
    // }
    // }
    // return true;
    // }

    // ----------------------------------------------------------------------------------------------------------------------
    // Q. EKO SPOJ problem function
    // static boolean isValidSolution(int arr[], int target, int mid) {
    // int woodCollected = 0;
    // for (int i = 0; i < arr.length; i++) {
    // if (arr[i] > mid) {
    // int currentTreeWood = arr[i] - mid;
    // woodCollected += currentTreeWood;
    // }
    // }
    // return (woodCollected >= target);
    // }

    // ----------------------------------------------------------------------------------------------------------------------
    // Q. Roti Paratha Problem
    // static boolean isValidAns(int totalParatha, int arr[], int totalCooks, int
    // mid) {
    // int parathaCount = 0;
    // for (int i = 0; i < arr.length; i++) {
    // int currentCookRank = arr[i];
    // int timeTaken = 0;
    // int j = 1;
    // while (timeTaken <= mid) {
    // if ((timeTaken + (j * currentCookRank)) <= mid) {
    // timeTaken = timeTaken + (j * currentCookRank);
    // parathaCount++;
    // j++;
    // } else {
    // break;
    // }
    // }
    // if (parathaCount >= totalParatha) {
    // return true;
    // }
    // }
    // return (parathaCount >= totalParatha);
    // }

    // ----------------------------------------------------------------------------------------------------------------------
    public static void main(String[] args) {
        // Q1. find Lower and upper bound of the array based on the target
        // int arr[] = { 10, 20, 20, 30, 30, 40, 50 };
        // int target = 300;

        // int startIndex = 0;
        // int endIndex = arr.length - 1;
        // int ans = 0;

        // LOWER BOUND CODE - (explaination in binarySearch.java)
        // while (startIndex <= endIndex) {
        // int mid = startIndex + (endIndex - startIndex) / 2;
        // if (arr[mid] >= target) {
        // ans = mid;
        // endIndex = mid - 1;
        // } else if (arr[mid] < target) {
        // startIndex = startIndex + 1;
        // }
        // }
        // System.out.println("the lower bound of " + target + " is : " + ans);

        // UPPER BOUND CODE -
        // while(startIndex <= endIndex){
        // int mid = startIndex + (endIndex - startIndex)/2;
        // if (arr[mid] <= target) {
        // startIndex = mid + 1;
        // } else if (arr[mid] > target) {
        // ans = mid;
        // endIndex = mid - 1;
        // }
        // }
        // System.out.println("the upper bound of " + target + " is : " + ans);

        // ---------------------------------------------------------------------------------------------------------------
        // Q2. find the total number of occurence of the target in sorted Array;
        // APPROACH - find upperBound and lowerBound and then subtract it to get
        // accurence
        // since LB - will gives it 1st occurence and UP will give index of next elem of
        // target

        // int startIndexUB = 0;
        // int endIndexUB = arr.length - 1;
        // int startIndexLB = 0;
        // int endIndexLB = arr.length - 1;
        // int AnsOfLB = arr.length;
        // int AnsOfUB = arr.length;

        // while (startIndexLB <= endIndexLB) {
        // int mid = startIndexLB + (endIndexLB - startIndexLB) / 2;
        // if (arr[mid] >= target) {
        // AnsOfLB = mid;
        // endIndexLB = mid - 1;
        // } else if (arr[mid] < target) {
        // startIndexLB = mid + 1;
        // }
        // }

        // while (startIndexUB <= endIndexUB) {
        // int mid = startIndexUB + (endIndexUB - startIndexUB) / 2;
        // if (arr[mid] <= target) {
        // startIndexUB = mid + 1;
        // } else if (arr[mid] > target) {
        // AnsOfUB = mid;
        // endIndexUB = mid - 1;
        // }
        // }

        // int result = AnsOfUB - AnsOfLB;
        // System.out.println("the elem " + target + " has occured " + result + " times
        // in the array");

        // ----------------------------------------------------------------------------------------------------------------------
        // Q3. find peak of the mountain
        // the left part should be in ascending order and the right part should be in
        // descending order - [1,2,5,3,0]

        // int arr[] = { 1, 2, 3, 4, 5, 3, 2 };
        // int start = 0;
        // int end = arr.length - 1;
        // int ans = -1;
        // while (start < end) {
        // int mid = start + (end - start) / 2;
        // if (arr[mid] < arr[mid + 1]) {
        // start = mid + 1;
        // } else {
        // end = mid;
        // }
        // }
        // System.out.println("the peak of the mountain is " + start);

        // ----------------------------------------------------------------------------------------------------------------------
        // Q4. find pivot index of rotated array
        // rotated array - sorted array but few elem rotated to first - [1,2,3,4,5] =
        // [4,5,1,2,3]
        // pivot index -> the element after which order changed - here its 5 (arr[1]),
        // till 5 it was sorted, then after 5 it become unsorted

        // APPROACH ->
        // divide the array in 2 sub section L1 and L2, L1 = [4,5] and L2 = [1,2,3];
        // based on the last element of the array which is 3, we can find if the mid is
        // in L1 or L2 - arr[mid] > arr[n] = L1 || arr[mid] <= arr[n] = L2

        // int arr[] = { 5, 6, 7, 1, 2, 3, 4 };
        // int first = 0;
        // int last = arr.length - 1;
        // int ans = arr.length - 1;
        // if(arr[start] < arr[last]){
        // System.out.println("No rotation in array");
        // }
        // while (first <= last) {
        // int mid = first + (last - first) / 2;
        // if (arr[mid] <= arr[arr.length - 1]) {
        // last = mid - 1;
        // } else {
        // ans = mid;
        // first = mid + 1;
        // }
        // }
        // System.out.println(ans);

        // ----------------------------------------------------------------------------------------------------------------------
        // Q5. Search the target in rotated sorted Array
        // APPROACH - find the pivot index using rotated sorted array binary search
        // this will give us 2 sub array L1 and L2
        // based on the target value, binary search in either of it

        // int arr[] = { 4,5,6,7,0,1,2 };
        // int target = 0;
        // int start = 0;
        // int end = arr.length - 1;
        // int pivotIndex = -1;

        // while (start <= end) {
        // int mid = start + (end - start) / 2;
        // if (arr[mid] <= arr[arr.length - 1]) {
        // end = mid - 1;
        // } else {
        // pivotIndex = mid;
        // start = mid + 1;
        // }
        // }
        // System.out.println("pivot index is " + pivotIndex);

        // int s1 = 0;
        // int e1 = pivotIndex;
        // int s2 = pivotIndex + 1;
        // int e2 = arr.length - 1;
        // int ans = -1;
        // if (pivotIndex == -1) {
        // ans = binarySearch(arr, s1, e2, target);
        // }
        // if (target >= arr[s1] && target < arr[e1]) {
        // ans = binarySearch(arr, s1, e1, target);
        // } else if (target >= arr[s2] && target < arr[e2]) {
        // ans = binarySearch(arr, s2, e2, target);
        // }
        // System.out.println("the target " + target + " lies at index " + ans);

        // ----------------------------------------------------------------------------------------------------------------------
        // Q6. find sqrt(x) using binary search
        // APPROACH -
        // the sqrt of n will lie between 0 to n (n/2 for optimized version) hence we
        // will apply binary search on that range
        // check if the mid is sqrt of n by doing n*n = x -> if no, move to left, since
        // the left will be always be bigger

        // int num = 56;
        // int start = 0;
        // int end = num;
        // double ans = -1;
        // if (num == 0)
        // System.out.println(0 + " is the square root of " + num);

        // while (start < end) {
        // int mid = start + (end - start) / 2;
        // if (mid * mid > num) {
        // end = mid - 1;
        // } else if (mid * mid <= num) {
        // ans = mid;
        // start = mid + 1;
        // }
        // }
        // System.out.println(ans + " is the square root of " + num); // integer root

        // // decimal point
        // double factor = 1;
        // int totalPrecision = 3;
        // for (int round = 1; round <= totalPrecision; round++) {
        // factor = factor / 10;
        // for (int i = 1; i < 10; i++) {
        // double newAns = ans + factor;
        // if (newAns * newAns == num) {
        // System.out.println("the squareRoot of " + num + " is : " + newAns);
        // break;
        // } else if (newAns * newAns < num) {
        // ans = newAns;
        // } else {
        // break;
        // }
        // }
        // }
        // System.out.println("the squareRoot of " + num + " is : " + ans);

        // ----------------------------------------------------------------------------------------------------------------------
        // Q7. Book Allocation problem

        // QUESTION:
        // multiple books with different number of pages, we need to allocate it to
        // "target" students
        // each student should get minimum 1 book, and allocation should be in continous
        // manner, not random
        // while allocating, there will be different ways, in which a student can
        // recieve maximum pages, we need to find the minimum possibility
        // ex. books = {10,20,30} , student = 2
        // allocation:
        // {10}{20,30} -> max = 50
        // {10,20}{30} -> max = 30
        // now we need to find minimum of this max value which is 30, therefore
        // {10,20}{30} is the answer

        // APPROACH:
        // the minimum page student needs to read will be 1 and maximum pages will be
        // the sum of all the pages
        // therefore range = 1 .... sum(n)
        // apply binary search on this range
        // check if mid is valid ans = brute force = add the pages of n books which will
        // be less than mid, then add the remaining books and should be less than mid
        // if the check fails, either book not get allocated, then mid is not correct
        // also since we cannot allocate pages through mid, then we need to go to right,
        // to get increased value of mid
        // again apply binary search on mid+1 and end, and find new mid, then use brute
        // force approach again
        // we will get the ans, this will be probable ans, but we need to find the best
        // one, so keep the s and move the end to mid-1 and try to find, if found update
        // the ans, else return the original ans

        // CODE :
        // int arr[] = { 10, 20, 30, 40, 50 };
        // int target = 2; // number of students

        // if (arr.length < target) {
        // System.out.println("less books, more student, cannot be allocated");
        // }

        // int sum = 0;
        // for (int i = 0; i < arr.length; i++) {
        // sum += arr[i];
        // } // to get the range from 1 to n;

        // int start = 0;
        // int end = sum;
        // int ans = -1;
        // while (start <= end) {
        // int mid = start + (end - start) / 2;
        // if (isValidAns(arr, target, mid)) { // if valid answer, store it in variable
        // and move to left
        // ans = mid;
        // end = mid - 1;
        // } else { // move to right
        // start = mid + 1;
        // }
        // }
        // System.out.println("ans: " + ans);

        // ----------------------------------------------------------------------------------------------------------------------
        // Q8. Painter Partition Problem
        // you have n number of painting boards with different length(value) and number
        // of painters k
        // find a way, the maximum time taken by painter is minimized

        // APPROACH:
        // 1. calculate the range from O to sum of all elem of array
        // 2. apply Binary Search and find the mid
        // 3. write function to find is it a valid ans
        // 4. if valid ans -> store it in answer and move to left, because if we can do
        // it in mid(ex. 20s) then we can anyway do in mid+ secs
        // again same approach, till you find 1 final ans

        // isValidAnsPPP :
        // 1. have painterCount and painterLength to keep track of current painter and
        // the
        // length that is being painted already
        // 2. run a loop on arr
        // 3. if the current arr[i] + paintedValue is less than mid, it means it can be
        // added in paintedLength so add
        // 4. but if its not, then increase the painterCount and reset the painterLength
        // to
        // 0 as new painter will start from 0
        // 5. if painterCount increase more than n number of painters we have, return
        // false
        // or if the current value arr[i] is greater than mid again return false
        // 6. else increase the painted length

        // CODE :
        // int arr[] = { 10, 20, 30, 40, 50 };
        // int painter = 3;
        // int range = 0;
        // for (int i = 0; i <= arr.length - 1; i++) {
        // range += arr[i];
        // }

        // int start = 0;
        // int end = range;
        // int ans = -1;
        // while (start <= end) {
        // int mid = start + (end - start) / 2;
        // if (isValidAnsPPP(arr, painter, mid)) {
        // ans = mid;
        // end = mid - 1;
        // } else {
        // start = mid + 1;
        // }
        // }
        // System.out.println("the minimum of maximum time taken by painter is " + ans +
        // " seconds");

        // ----------------------------------------------------------------------------------------------------------------------
        // Q9. Aggresive Cow Problem
        // place cows in stalls k and find the mazximum of minimum distance between cow

        // ----------------------------------------------------------------------------------------------------------------------
        // Q10. EKO SPOJ
        // Q - we have array of trees with each element reps tree height, we also have
        // target which is the amount of wood we need to collect
        // now we have a sawblade which runs at H height and cuts all the trees in front
        // of it, if any tree height is smaller than H, 0 wood is collected from it
        // task is to find the maximum height at which we can cut to get minimum target
        // amount
        // of wood

        // CODE :
        // int arr[] = { 20, 15, 10, 17 };
        // int target = 7;
        // int ans = 0;
        // int start = 0;
        // int maximum = 0;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > maximum) {
        // maximum = arr[i];
        // }
        // }
        // int end = maximum;
        // while (start <= end) {
        // int mid = start + (end - start) / 2;
        // if (isValidSolution(arr, target, mid)) {
        // ans = mid;
        // start = mid + 1;
        // } else {
        // end = mid - 1;
        // }
        // }
        // System.out.println("answer is " + ans);

        // ----------------------------------------------------------------------------------------------------------------------
        // Q11. ROTI PARATA
        // Q - you are given N number of roti which has to be cooked by C number of
        // cooks
        // each Cook has Rank R, if cook has rank R it will take R-mins to cook first
        // roti, 2R-to cook second roti, 3R-to cook 3rd roti, etc
        // task - find the minimum amount of time required to cook all N parathas
        // Ex. R= 10, C= 4, R=[1,2,3,4];

        // APPROACH :
        // 1. find the range, S=0 and E= R * (n*(n+1))/2 -> this is the total time taken
        // by worse performing cook
        // 2. apply BS on this and find mid, use that mid to solve isValidAns function
        // 3. based on response, either move left or right and store the possible ans

        // CODE:
        // int arr[] = { 10, 20, 30, 40 };
        // int C = 4;
        // int R = 10;
        // int highestRank = -1;
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > highestRank) {
        // highestRank = arr[i];
        // }
        // }
        // int ans = 0;
        // int start = 0;
        // int end = highestRank * (R * (R + 1) / 2);
        // while (start <= end) {
        // int mid = start + (end - start) / 2;
        // if (isValidAns(R, arr, C, mid)) {
        // ans = mid;
        // end = mid - 1;
        // } else {
        // start = mid + 1;
        // }
        // }
        // System.out.print(ans + " --ans");

        // ----------------------------------------------------------------------------------------------------------------------
        // Q12. Search in a nearly sorted Array
        // you have a nearly sorted array and a target K, find if the K exist in the arr
        // nearly/almost sorted - in sorted array if the value is at I index, then in
        // nearly sorted array it will be on i, i+1 or i-1 index

        // CODE:
        // int arr[] = { 10, 30, 20, 40, 50 };
        // int target = 10;
        // int start = 0;
        // int end = arr.length - 1;
        // int ans = 0;
        // while (end >= start) {
        // int mid = start + (end - start) / 2;
        // if (arr[mid] == target) {
        // ans = mid;
        // break;
        // } else if (mid + 1 > arr.length && target == arr[mid + 1]) {
        // ans = mid + 1;
        // break;
        // } else if (mid - 1 <= 0 && target == arr[mid - 1]) {
        // ans = mid - 1;
        // break;
        // }
        // if (arr[mid] > target) {
        // end = mid - 2;
        // }
        // if (arr[mid] < target) {
        // start = mid + 2;
        // }
        // }
        // System.out.println("the target " + target + " lies at the index " + ans);

        // ----------------------------------------------------------------------------------------------------------------------
        // Q13. find single non duplicate element in the array

        // CODE:
        // int arr[] = { 10, 10, 20, 20, 30, 40, 40 };
        // int start = 0;
        // int end = arr.length - 1;
        // while (start <= end) {
        // int mid = start + (end - start) / 2;
        // if (arr[mid] != arr[mid + 1] && arr[mid] != arr[mid - 1]) {
        // System.out.println("the single element in the duplicate array is " +
        // arr[mid]);
        // break;
        // }
        // if (arr[mid] != arr[mid - 1] && arr[mid] == arr[mid + 1]) {
        // if ((mid & 1) == 1) {
        // end = mid - 1;
        // } else {
        // start = mid + 1;
        // }
        // } else if (arr[mid] == arr[mid - 1] && arr[mid] != arr[mid + 1]) {
        // if ((mid & 1) == 1) {
        // start = mid + 1;
        // } else {
        // end = mid - 1;
        // }
        // }
        // }

        // ----------------------------------------------------------------------------------------------------------------------
        // Q14. Search in 2D matrix
        // each row will be sorted and 1st elem of n+1 row will be greater than last
        // element of n row

        // APPROACH:
        // in reality, there is no 2D array and element exist in single row
        // so we will apply binary search on 1D array only and then give the 2D indexes
        // of the final answer
        // we can find any elem position by applying 2 formulas on 2D matrix
        // rowIndex = mid/totalCol Ex. 6/4 = 1, therefore rowIndex = 1;
        // colIndex = mid%totalCol Ex. 6%4 = 2, there for colIndex = 2;
        // therefore the mid lies on arr[1][2] which value is 16

        // CODE :
        // int arr[][] = { { 1, 3, 5, 7 }, { 10, 11, 16, 20 }, { 23, 30, 34, 60 } };
        // int target = 16;
        // int totalRow = arr.length;
        // int totalCol = arr[0].length;
        // int totalSize = totalRow * totalCol;
        // boolean isFound = false;
        // int start = 0;
        // int end = totalSize - 1;

        // while (start <= end) {
        // int mid = start + (end - start) / 2;
        // int rowIndex = mid / totalCol;
        // int colIndex = mid % totalCol;
        // if (arr[rowIndex][colIndex] == target) {
        // isFound = true;
        // System.out.println("target " + target + " exist at [" + rowIndex + "][" +
        // colIndex + "]");
        // break;
        // } else if (arr[rowIndex][colIndex] > target) {
        // end = mid - 1;
        // } else {
        // start = mid + 1;
        // }
        // }
        // if (!isFound) {
        // System.out.println("target " + target + " does not exist");
        // }

        // ----------------------------------------------------------------------------------------------------------------------
        // Q15. Search in 2D matrix - level 2 (non binary search problem)
        // same as Q14. sorted array - row and column wise but the first element of n+1
        // array won't be greater than last
        // element of n array - rowIndex colIndex formula will not work here

        // APPROACH
        // we will travel the matrix in 2 direction left and down, since it is sorted
        // array, the left will always be smaller and down will always be bigger
        // we will keep doing this until we reach the solution

        // int arr[][] = { { 1, 3, 5, 7 }, { 2, 10, 56, 200 }, { 3, 30, 34, 60 } };
        // int target = 200;
        // int totalRow = arr.length;
        // int totalCol = arr[0].length;
        // boolean isFound = false;
        // int currentRow = 0;
        // int currentCol = totalCol - 1;
        // while (currentRow < totalRow && currentCol >= 0) {
        // if (arr[currentRow][currentCol] == target) {
        // isFound = true;
        // System.out.println("target " + target + " exist at [" + currentRow + "][" +
        // currentCol + "]");
        // break;
        // } else if (arr[currentRow][currentCol] > target) {
        // currentCol--;
        // } else {
        // currentRow++;
        // }
        // }
        // if (!isFound) {
        // System.out.println("the target " + target + " does not exist in the arr");
        // }


        
    }
}
