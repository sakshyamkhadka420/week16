package week16workshop;
import java.util.Scanner;
public class qno2{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter a string: ");
        String input=sc.nextLine();
        
        String trimmed=input.trim();
        System.out.println("Trimmed String: \""+trimmed+"\"");
        
        if (trimmed.length() >=10){
            String firstTen=trimmed.substring(0, 10);
            System.out.println("First 10 characters: \""+firstTen+"\"");
        }else{
            System.out.println("The string has fewer than 10 characters: \""+trimmed+"\"");
        }
        
        String[] words=trimmed.split("\\s+");
        System.out.println("Words in the string: ");
        for(String word: words){
            System.out.println(word);
        }
        
        sc.close();
    }
}