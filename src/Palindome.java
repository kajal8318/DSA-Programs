import java.util.Locale;

public class Palindome {
    public static boolean isPalindrome(String s){
        s=s.toLowerCase().replaceAll("[^a-z0-9]", "");
        int start=0;
        int end=s.length()-1;

        while(start<=end){
            if(s.charAt(start)!=s.charAt(end)){
                return false;
            }else{
                start++;
                end--;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        System.out.println(isPalindrome("ABc%$cba"));
    }


}
