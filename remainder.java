import java.util.Scanner;

public class remainder {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
        System.out.println("enter the remainder ");
        int remainder =sc.nextInt();
        double dive=num%remainder;
        System.out.println(dive);
    }
    
}
