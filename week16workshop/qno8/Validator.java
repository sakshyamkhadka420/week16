package week16workshop.qno8;
public class Validator{
public static boolean isValidCitizenship(String cit){
    if(cit.length() != 10) return false;
    if(cit.charAt(2) != '-') return false;
    
    for(int i=0; i<cit.length(); i++){
        if(i==2) continue;
        if (!Character.isDigit(cit.charAt(i))) return false;
    }
    return true;
}
public static boolean isValidPhone(String phone) {
    return phone.matches("^(98|97)\\d{8}$");
}
}