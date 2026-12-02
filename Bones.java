import java.util.Scanner;

public class Bones {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("enter the you =");
       double salat=sc.nextDouble();
       System.out.println("salat="+salat);
       System.out.println("enterv the experience");
       int experience=sc.nextInt();
       double bones;
       if(experience>=10){
        bones=salat*0.20;
        
        
       }
       else if(experience>=5){
        bones=salat*0.10;
       
       }
       else{
        bones=salat*0.50;
       
       }
        System.out.println("bones="+bones);
       

    }
    
}
