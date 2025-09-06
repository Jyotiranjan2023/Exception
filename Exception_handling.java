package in.kgcoding;

import java.util.*;

public class Exception_handling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Current Balance- ");
        int cb = sc.nextInt();

        System.out.println("Enter the Withdraw Balance- ");
        int wb = sc.nextInt();

        try {
            if (cb < wb) {
                throw new ArithmeticException("Insufficient Balance");
            }
            cb = cb - wb;
            System.out.println("Transaction Successful");
            System.out.println("Current Balance is " + cb);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
            System.out.println("Current Balance is " + cb);
        }

        sc.close();
    }
}
