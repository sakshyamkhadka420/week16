package week16workshop;
import java.util.Scanner;
public class qno7{
    public static boolean isValidPhone(String phone){
        return phone.matches("^(98|97)\\d{8}$");
    }
    
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter a Nepalese phone number: ");
        String phone=sc.nextLine();
        
        if(isValidPhone(phone)){
            System.out.println("Valid Nepalese phone number.");
        }else{
            System.out.println("Invalid Nepalese phone number.");
        }
        sc.close();
    }
}