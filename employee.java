import java.util.Scanner;

public class employee {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("basic salary");
        double basicsalary=sc.nextDouble();
        double hra=basicsalary*0.10;
        double da=basicsalary* 0.20;
        double grosssalary=basicsalary+hra+da;
        System.out.println("hra="+hra);
        System.out.println("da="+da);
        System.out.println("grassalary="+grosssalary);
    }
    
}
