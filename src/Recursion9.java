import static java.util.Collections.enumeration;

public class Recursion9 {
    public static void main(String[] args) {
        System.out.println(count(301030405));

    }
    public static int count(int n){
        return  enume(n,0);
    }

    private static int enume(int n, int c) {
        if(n==0){
            return c;
        }
        int rem =n%10;
        if(rem==0){
            return enume(n/10,c+1);
        }
        return enume(n/10 ,c);
    }
}
