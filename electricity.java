import java.util.Scanner;

public class electricity {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int ele=sc.nextInt();
        System.out.println("ele="+ele);
        if(ele>100){
            System.out.println("electricity="+(ele*2));
        }
        else if(ele>200){
            System.out.println("electricity="+(ele*3));
        }
        else{
            System.out.println("electricity="+(ele*5));
        }
    }
    
}
