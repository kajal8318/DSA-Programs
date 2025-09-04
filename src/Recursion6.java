public class Recursion6 {
    public static void main(String[] args) {
        int result = 891;
//        System.out.println(sumOfDigit(result));
        System.out.println(productOfDigit(result));

    }
//    static int sumOfDigit(int n){
//        if(n==0){
//            return n;
//        }
//        return (n%10)+ sumOfDigit(n/10);
//
//    }
    static int productOfDigit(int n){
        if(n==0){
            return 1;
        }
        return (n%10)* productOfDigit(n/10);

    }
}
