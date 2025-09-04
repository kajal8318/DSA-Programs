package Math.Dsa;

public class FilterString {
    public static void main(String[] args) {
        System.out.println( filter("abbcada"));

    }
    public static String filter(String up){
//        if(up.isEmpty()) {
//            System.out.println(p);
//            return;
//        }
//        char ch=up.charAt(0);
//        if(ch=='a'){
//            filter(p,up.substring(1));
//        }else{
//          filter(p+ch, up.substring(1));
//        }
        if(up.isEmpty()) {
            return "";
        }
        char ch=up.charAt(0);
        if(ch=='a'){
           return filter(up.substring(1));
        }else{
           return ch+ filter(up.substring(1));
        }

        }
    }

