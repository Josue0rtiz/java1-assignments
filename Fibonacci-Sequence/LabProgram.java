import java.util.Scanner;

public class LabProgram {
   
    public static int fibonacci(int n) {
        /* F: 0 1 1 2 
         * 0: l r 
         * 1: l r t
         *      l r
         * 2:   l r t
         *        l r
         */

        int i, temp, left, right;
        left = 0;
        right = 1;
        if (n < 0) {
            return -1;
        }
        for (i = 0; i < n; i++) {
            temp = left + right;
            left = right;
            right = temp;
        }
        return left;
    }
   
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        int startNum;
      
        startNum = scnr.nextInt();
        System.out.println("fibonacci(" + startNum + ") is " + fibonacci(startNum));
   }
}

