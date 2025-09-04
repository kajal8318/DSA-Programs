public class Recursion8 {
    public static void main(String[] args) {
        int n=121;
        int rev=palin(n,0);
        if(rev==n){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }

    }
    static int palin(int n,int rev){

        if(n==0){
            return rev;
        }
        rev=(rev*10)+(n%10);
        return palin(n/10, rev);


    }
}
