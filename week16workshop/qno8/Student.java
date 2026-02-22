package week16workshop.qno8;
public class Student{
    private String name;
    private int age;
    private String school;
    private int grade;
    private String citizenship;
    private String phone;
    
    public Student(String name, int age, String school, int grade, String citizenship, String phone){
        this.name=name.trim();
        this.age=age;
        this.school=school.trim();
        this.grade=grade;
        this.citizenship=citizenship.trim();
        this.phone=phone.trim();
    }
    
    public String getName(){return name;}
    public int getAge(){return age;}
    public String getSchool(){return school;}
    public int getGrade(){return grade;}
    public String getCitizenship(){return citizenship;}
    public String getPhone(){return phone;}
    
    public String getNameInitials(){
        String[] parts=name.split("\\s+");
        StringBuilder sb=new StringBuilder();
        for(String part: parts){
            sb.append(part.charAt(0)).append(".");
        }
        return sb.toString();
    }
    
    @Override
    public String toString(){
        return String.format("%s | %d | Grade %d | %s", name, age, grade,school);
    }
}