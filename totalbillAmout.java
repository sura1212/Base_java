import java.util.Scanner;

public class totalbillAmout {
    Scanner sc=new Scanner(System.in);
    void totalbill(){
         System.out.println("enter the price iteam");
         double price=sc.nextDouble();
         System.out.println("price="+price);
         double gst=price*0.2;
         double desecount=price*0.10;
         System.out.println("gst="+gst);
         System.out.println("bill price ="+(price+gst-desecount));
    }
   
    public static void main(String[] args) {
        totalbillAmout t=new totalbillAmout();
        t.totalbill();
        
    }
    
}
