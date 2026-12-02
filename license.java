import java.util.Scanner;

public class license {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        if(age<=18){
            System.out.println("apply for  driving license"+age);
        }
        else{
            System.out.println("not apply for  driving license");
        }
    }
    
}
