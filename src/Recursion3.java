public class Recursion3 {

    public static void main(String[] args) {
        String palindrome="abcda";
        System.out.println(isPalindrome(palindrome));

    }
    public static boolean isPalindrome(String str){
        if(str.length()<=1){
            return true;
        }
        char first=str.charAt(0);
        char second=str.charAt(str.length()-1);
        if(first!=second)
            return false;

        String remain=str.substring(1,str.length()-1);
        return isPalindrome(remain);

    }
}
