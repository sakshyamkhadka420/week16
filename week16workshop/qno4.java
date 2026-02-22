package week16workshop;
import java.util.Scanner;
public class qno4{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter a string: ");
        String input= sc.nextLine();
        
        String upper=input.toUpperCase();
        System.out.println("Uppercase: "+upper);
        
        String lower=input.toLowerCase();
        System.out.println("lowercase: "+lower);
        
        String titleCase=toTitleCase(input);
        System.out.println("Title Case:"+titleCase);
        
        sc.close();
    }
    
    public static String toTitleCase(String str){
        String[] words=str.split(" ");
        StringBuilder titleCase=new StringBuilder();
        
        for(String word: words){
            if(word.length()>0){
                titleCase.append(Character.toUpperCase(word.charAt(0)))
                         .append(word.substring(1).toLowerCase())
                         .append(" ");
            }
        }
        return titleCase.toString().trim();
    }
}