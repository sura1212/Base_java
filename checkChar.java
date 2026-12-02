import java.util.Scanner;

public class checkChar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char c=sc.next().charAt(0);
        if(Character.isUpperCase(c)){
            System.out.println("is upper case");
        }
        else if(Character.isLowerCase(c)){
            System.out.println("is lowercse");
        }
        else if(Character.isDigit(c)){
            System.out.println("is a digth");
        }
        else {
            System.out.println("is spacechar"+Character.isSpaceChar(c));
        }
        

    }
    
}
