public class Funreve {
    public static void main(String[] args) {
        funRev(6);

    }
    public static void funRev(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        funRev(n-1);
        System.out.println(n);
    }
}
