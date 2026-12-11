package Arrays;

public class kadanesAlgo {
    public static void main(String[] args){
        // Q. find the subArray - a continous part of Array, whos sum is maximum
        // Ex. [2,3,1,-5,2] -> here the total sum is 3, but the sum of subArray - [2,3,1] is 6, so in the answer we need to find this sub Array;

        //APPROACH 1 - find all the sub array and find sum of all of them and then compare which is the maximum
        //For this we will need 3 loop which will result in O(n^3) time complexity


        // KADANE'S APPROACH - 
        // get 2 variable sum and maxSum to keep track - set its value based on condition (sum += arr[i]) and  (sum > MaxSum ? maxSum = sum)
        // if at any point if sum becomes -ve, make it 0

        int arr[] = {-2,1,-3,4,-1,2,1,-5,4};
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
            if(sum > maxSum){
                maxSum = sum;
            }
            if(sum < 0){
                sum = 0;
            }
        }
        System.out.println(maxSum);
    }
}
