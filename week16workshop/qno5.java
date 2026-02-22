package week16workshop;
import java.util.Scanner;
public class qno5{
    public static void main(String[]args){
        
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter the initial string: ");
        String initial=sc.nextLine();
        
        StringBuilder sb=new StringBuilder(initial);
        
        System.out.println("Enter a second string to append: ");
        String second=sc.nextLine();
        sb.append(second);
        
        System.out.println("Enter an integer to append: ");
        int number=sc.nextInt();
        sb.append(number);
        
        System.out.println("Enter a special character to append: ");
        char specialChar=sc.next().charAt(0);
        sb.append(specialChar);
        
        System.out.println("Final modified string: "+sb.toString());
        
        sc.close();
    }
}