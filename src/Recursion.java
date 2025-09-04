import org.w3c.dom.ls.LSOutput;

public class Recursion {
    public static void main(String[] args) {
        int result=fibonacci(4);
        System.out.println(result);
        System.out.println(fibonacci(7));

    }
    public static  int fibonacci(int n){
        if(n==0||n==1){
            return n;
        }

        return fibonacci(n-1)+fibonacci(n-2);

    }

}
