import java.util.Scanner;

public class minutes {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int minutes=sc.nextInt();
        System.out.println("minutes="+minutes);
        int hours=minutes/60;
        int remainingmin=minutes%60;
        System.out.println("hours="+hours);
        System.out.println("min="+remainingmin);
    }
    
}
