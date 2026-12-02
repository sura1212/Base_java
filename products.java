import java.util.Scanner;

public class products {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the price of products");
        double products=sc.nextDouble();
        System.out.println("enter the no of units");
        int units=sc.nextInt();
        double totalbill=products*units;
        System.out.println("totalbill="+totalbill);
    }
    
}
