public class Solution {
    public static void main(String[] args) {
        String s= "my name is kajal";

        String[] words = s.split(" ");


        StringBuilder result = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i]+ " ");

        }


    }
    }

