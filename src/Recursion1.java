public class Recursion1 {
    public static void main(String[] args) {
        int ans=factorial(4);
        System.out.println(ans);

    }
    public static int factorial(int n){
        if(n==1||n==0){
            return 1;
        }
        return n*factorial(n-1);
    }
}
