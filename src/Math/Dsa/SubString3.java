package Math.Dsa;

import javax.swing.plaf.IconUIResource;

public class SubString3 {
    public static void main(String[] args) {
        System.out.println(Filter("bskcoamrug"));

    }
    public static String Filter(String a){
        if(a.isEmpty()){
            return "";
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0; i<a.length(); i++){
            if(a.charAt(i)!='a') {
                sb.append(a.charAt(i));
            }
        }
        return sb.toString();
    }
}
