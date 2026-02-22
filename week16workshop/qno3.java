package week16workshop;
import java.util.Scanner;
public class qno3{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter a String: ");
        String input=sc.nextLine();
        
        System.out.println("Enter index: ");
        int idx=sc.nextInt();
        sc.nextLine();
        System.out.println(idx>=0 && idx<input.length()
        ? "Character at" + idx + ": "+ input.charAt(idx)
        : "Invalid index!");
        
        System.out.println("Enter a character to find: ");
        char ch=sc.nextLine().charAt(0);
        int pos=input.indexOf(ch);
        System.out.println(pos != -1
        ? "First occurrence of ' " + ch + " ' at index: " +pos
        : "Character not found");
        
        System.out.println("Enter a word to check: ");
        String word=sc.nextLine();
        System.out.println(input.contains(word)
        ?"Word\""+word+"\"found at index: "+input.indexOf(word)
        : "Word not found.");
        sc.close();
    }
}