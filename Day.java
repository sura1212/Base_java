import java.util.Scanner;

public class Day {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the days");
        int days=sc.nextInt();
        System.out.println("day="+days);
        try {
             int  year=days/365;
            int remainingdays=year%365;
            int weeks=remainingdays/7;
            System.out.println("year="+year);
            System.out.println("remainingday="+remainingdays);
            System.out.println("weeks="+weeks);
            
        } catch (Exception e) {
            System.out.println("error"+e);
        }
       

       
            
        }
    }
    

