import com.sun.source.tree.BreakTree;

import java.lang.foreign.StructLayout;
public class Recursion7 {
    static int sum = 0;

    static int rev(int n) {
        if (n == 0) {
            return sum;  // Return the accumulated reversed number
        }
        int rem = n % 10;
        sum = sum * 10 + rem;
        return rev(n / 10);
    }

    public static void main(String[] args) {
        int n = 123;
        System.out.println("Reversed number: " + rev(n));
    }



}
