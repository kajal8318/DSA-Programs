package Math.Dsa;

public class SubString2 {
    public static void main(String[] args) {
        System.out.println(Filter("adcjappleseu"));

    }
    public static String Filter(String up){
        if(up.isEmpty()){
            return "";
        }
        if(up.startsWith("apple")){
            return Filter(up.substring(5));
        }else{
            return up.charAt(0)+Filter(up.substring(1));
        }
    }
}
