import java.util.Scanner;

public class validtriangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double s1=sc.nextDouble();
        double s2=sc.nextDouble();
        double s3=sc.nextDouble();
        if(s1+s2>s3){
            System.out.println("is triangle");
        }
        else if(s2+s3>s1){
            System.out.println("is triangle");
        }
        else if(s3+s1>s2){
            System.out.println("is triangle");
        }
        else {
            System.out.println("is not triangle");
        }
    }
    
}
