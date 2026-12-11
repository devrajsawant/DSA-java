import java.util.Scanner;

public class stringBasic {
    public static void main(String[] s) {
        // take input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String to check if its palindrome : ");
        String str = sc.nextLine();
        sc.close();
        str = str.toLowerCase();
        // processing and output
        String newStr = new String();
        for(int i = str.length()-1; i >= 0; i--){
            newStr += str.charAt(i);
        }

        if(newStr.equals(str)){
            System.out.println("Yes it is palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }

}
