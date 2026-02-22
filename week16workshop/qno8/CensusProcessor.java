package week16workshop.qno8;


import java.util.*;

public class CensusProcessor {
    public static Student[] parseCSV(String[] csvData) {
        List<Student> students = new ArrayList<>();
        for (int i = 1; i < csvData.length; i++) {
            String[] fields = csvData[i].split(",");
            if (fields.length == 6) {
                try {
                    String name = fields[0].trim();
                    int age = Integer.parseInt(fields[1].trim());
                    String school = fields[2].trim();
                    int grade = Integer.parseInt(fields[3].trim());
                    String citizenship = fields[4].trim();
                    String phone = fields[5].trim();
                    students.add(new Student(name, age, school, grade, citizenship, phone));
                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid record: " + csvData[i]);
                }
            }
        }
        return students.toArray(new Student[0]);
    }

    public static List<Student> findBySchool(Student[] students, String school) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getSchool().equalsIgnoreCase(school)) result.add(s);
        }
        return result;
    }

    public static int countByGrade(Student[] students, int grade) {
        int count = 0;
        for (Student s : students) {
            if (s.getGrade() == grade) count++;
        }
        return count;
    }

    public static double averageAge(Student[] students) {
        int sum = 0;
        for (Student s : students) sum += s.getAge();
        return (double) sum / students.length;
    }

    public static Student findLongestName(Student[] students) {
        Student longest = students[0];
        for (Student s : students) {
            if (s.getName().length() > longest.getName().length()) longest = s;
        }
        return longest;
    }
}