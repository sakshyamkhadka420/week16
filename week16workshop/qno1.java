package week16workshop;
import java.util.Scanner;
public class qno1{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter the first string: ");
        String str1=sc.nextLine();
        
        System.out.println("Enter the second string: ");
        String str2=sc.nextLine();
        
        String combined=str1.concat(str2);
        System.out.println("Combined String: "+combined);
        
        System.out.println("Enter the third string to compare: ");
        String str3=sc.nextLine();
        
        if(combined.equals(str3)){
            System.out.println("The combined string is equal to the third string.");
        }else{
            System.out.println("The combined string is not equal to the third string.");
        }
        sc.close();
    }
}