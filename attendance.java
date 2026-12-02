import java.util.Scanner;

public class attendance {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int attendance =sc.nextInt();
        System.out.println("attendance="+attendance);
        if(attendance<75){
            System.out.println("low attendance 75%"+attendance );
        }
        else{
            System.out.println("attendance  the more the 75%"+attendance );
        }
    }
    
}
