package searching;

public class binarySearch {
    public static void main(String[] args) {
        // WHEN -
        // 1. when data is in monotonic (sorted in Asc or Des order);
        // 2. use only with data structure that can be randomly access using index, ex.
        // array
        // 3. the data structure should be easy to divide in parts

        // Time complexity - O(logN)
        // ex. for 1000 operation -> O(n) = 1000 comparison, but O(logN) => 10
        // comparison, hence BS is very efficient algo

        // APPROACH :
        // know starting S and ending index E
        // calculate the mid -> S+E / 2
        // divide array in 3 parts using mid -> left, mid, right
        // compare the target value with mid
        // based on the target value it will go to either left or right
        // to go, just change the start/end index to that small sub array
        // do the same approach in that small sub array - cal mid and then check the
        // left/right part
        // do this till we get S and E on same element
        // if that last elem is same as target return true else false (target doesn't
        // exist in the array)

        int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
        int target = 1;

        int startIndex = 0;
        int endIndex = arr.length - 1;
        boolean isFound = false;
        while (startIndex <= endIndex) {
            int midIndex = startIndex + (endIndex - startIndex) / 2;
            // System.out.println(" |sta= " + startIndex + " |end= " + endIndex + " |mid= "
            // + midIndex + " |arr[mid]= " + arr[midIndex]);
            if (arr[midIndex] == target) {
                isFound = true;
                System.out.println("elem " + target + " exist at position " + midIndex);
                break;
            } else if (arr[midIndex] > target) {
                endIndex = midIndex - 1;
            } else if (arr[midIndex] < target) {
                startIndex = midIndex + 1;
            }
        }
        if (isFound == false) {
            System.out.println("elem " + target + " does not exist in the array ");
        }

        // mid can be calculated = start + end / 2
        // but there can be exception where array is so big that mid goes out of range
        // of integer and cause issue
        // hence we do mid = start + (end - start)/2;

        // ---------------------------------------------------------------------------------------------------------------

        // LOWER BOUND -
        // --------------

        // possibility 1
        // ================
        // if the element exist in the array, then the first occurence is
        // the lower bound
        // EX. [1,2,3,3,3,4] -> index 2 is the lower bound

        // APPROACH :
        // use binary search and find the target
        // if we find it, store that index in the answer, because there can be
        // possibility, of that same value we can get in smaller index
        // now search the left part by moving the end index to mid - 1;
        // perform binary search again and if we find target again, update the answer
        // with new index

        // possibility 2
        // ==============
        // if the element does not exist in the array, then the first element bigger
        // than the target is lower bound
        // Ex. [1,2,3,4,6,7,9] target = 5 -> 5 does not exist, so the first elem bigger
        // than it is 6 , therefore the lower bound is index of 6 which is 4

        // APPROACH :
        // perform binary search, since the element doesn't exist we will get mid which is closest to the target


        //------------------------------------
        // UPPER BOUND
        // the first bigger element than the given target value
        // arr[mid] <= target --> move right // because we are not interested in smaller than or equal to values
        // arr[mid] > target --> store the answer and move to left
        // 
    }
}
