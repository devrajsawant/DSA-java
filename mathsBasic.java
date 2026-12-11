public class mathsBasic {
    public static void main(String[] args) {
        // int num = 153;

        // 1. print digits of a number
        // while (num > 0) {
        // int mod = num % 10;
        // System.out.println(mod);
        // num = num / 10;
        // }
        // ------------------------------------

        // 2. count digits
        // int count = 0;
        // while(num > 0){
        // count++;
        // num = num / 10;
        // }
        // System.out.println(count);
        // ------------------------------------

        // 3. sum of digits of number
        // int sum = 0;
        // while(num > 0){
        // sum += num%10;
        // num = num / 10;
        // }
        // System.out.println(sum);
        // ------------------------------------

        // 4. Reverse a number
        // int newNum = 0;
        // while (num > 0) {
        // newNum = (newNum * 10) + num % 10;
        // num = num / 10;
        // }
        // System.out.println(newNum);
        // ------------------------------------

        // 5. Check Palindrome
        // int firstNum = num;
        // int newNum = 0;
        // while (num > 0) {
        // newNum = (newNum * 10) + num % 10;
        // num = num / 10;
        // }
        // if(newNum == firstNum){
        // System.out.println("palindrome");
        // }else{
        // System.out.println("not a palindrome");
        // }
        // ------------------------------------

        // 6. Check Prime Number
        // boolean isPrime = num >= 2;
        // for (int i = 2; i < num; i++) {
        // if (num % i == 0) {
        // isPrime = false;
        // }
        // }
        // System.out.println(isPrime);
        // ------------------------------------

        // 7. Armstrong Number - the sum of cube of digit of a number==number - ex. 153
        // int firstNum = num;
        // int secondNum = 0;
        // while (num > 0) {
        //     int a = num % 10;
        //     int cubeNum = a * a * a;
        //     secondNum = secondNum + cubeNum;
        //     num = num / 10;
        // }
        // if (firstNum == secondNum) {
        //     System.out.println("armstrong Number");
        // } else {
        //     System.out.println("not armstrong");
        // }

    }
}
