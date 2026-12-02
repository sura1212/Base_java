import java.util.Scanner;

public class digit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        System.out.println("digit="+num);
         if (num >= 10 && num <= 99) {
            System.out.println("Two-digit number");
        } else if (num >= 100 && num <= 999) {
            System.out.println("Three-digit number");
        } else if (num >= 1000) {
            System.out.println("More-than-three-digit number");
        } else {
            System.out.println("Single-digit number");
        }
       
    }
}
