import java.util.Scanner;

public class middle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        int num3=sc.nextInt();
        if(num1>num2 |num1>num3 && num1<num3|num1<num2){
            System.out.println("yes the num1 in middle value");
        }
        else if(num2>num1 |num2>num3 && num2<num3 |num2<num3){
            System.out.println("yes the num2 is middle value");

        }
        else if (num3>num1|num3>num2 && num3<num2| num3<num1){
            System.out.println("yes the num3 is middle value");
        }
        else{
            System.out.println(" noo ***");
        }
    }
    
}
