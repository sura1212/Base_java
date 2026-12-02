import java.util.Scanner;

public class typeoftriangle {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        double s1=sc.nextDouble();
        double s2=sc.nextDouble();
        double s3=sc.nextDouble();
        if( s1==s2 && s2==s3 && s3==s1){
            System.out.println(" equilateral is");
        }
        else if( s1==s2 && s3!=s2 && s3!=s1){
            System.out.println("is isosceles");
        }
        else {
            System.out.println("is scalene");
        }
    }
    
}
