import java.util.Scanner;

public class Gst {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the price of products");
        double price=sc.nextDouble();
        double gst=price*0.2;
        System.out.println("toatal amout="+(price+gst));
    }
    
}
