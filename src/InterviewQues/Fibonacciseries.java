package InterviewQues;

import java.util.Scanner;

public class Fibonacciseries {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the range");
        int num=sc.nextInt();
        int first=0, second=1;
        for(int i=2; i<=num; i++){
            System.out.print(first +" ");
            int temp;
            temp=first+second;
            first=second;
            second=temp;
        }
    }
}
