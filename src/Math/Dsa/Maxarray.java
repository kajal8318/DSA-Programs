package Math.Dsa;

public class Maxarray {
public static void main(String[] args) {
    int[] arr = {42, 54, 24, 76, 23};
    int max = arr[0];
    int min = arr[0];

    for (int num : arr) {
        max = (num > max) ? num : max;// Ternary operator to update max
        min = (num < max) ? num : min;
    }

    System.out.println("Maximum value in array: " + max);
    System.out.println("Minimum value in array: " + min);
}
}
