package week16workshop.qno8;

import java.util.*;

public class ReportGenerator {
    public static String generateCensusReport(Student[] students) {
        StringBuilder sb = new StringBuilder();
        int validCount = 0, invalidCount = 0;
        for (Student s : students) {
            if (Validator.isValidCitizenship(s.getCitizenship()) && Validator.isValidPhone(s.getPhone())) {
                validCount++;
            } else {
                invalidCount++;
            }
        }
        sb.append("===== NEPAL STUDENT CENSUS REPORT =====\n");
        sb.append(String.format("Total: %d | Valid: %d | Invalid: %d\n\n", students.length, validCount, invalidCount));
        sb.append("Student List:\n");
        for (Student s : students) {
            boolean valid = Validator.isValidCitizenship(s.getCitizenship()) && Validator.isValidPhone(s.getPhone());
            sb.append(String.format("%-6s %-25s Age:%-3d Grade:%-2d Status:%s\n",
                    s.getNameInitials(), s.getName(), s.getAge(), s.getGrade(), valid ? "Valid" : "Invalid"));
        }
        sb.append("\nStatistics:\n");
        sb.append(String.format("Average Age: %.2f\n", CensusProcessor.averageAge(students)));
        sb.append("Longest Name: " + CensusProcessor.findLongestName(students).getName() + "\n");
        Map<String, Integer> schoolCounts = new HashMap<>();
        for (Student s : students) {
            schoolCounts.put(s.getSchool(), schoolCounts.getOrDefault(s.getSchool(), 0) + 1);
        }
        sb.append("Counts per School:\n");
        for (Map.Entry<String, Integer> entry : schoolCounts.entrySet()) {
            sb.append(String.format("%s: %d\n", entry.getKey(), entry.getValue()));
        }
        return sb.toString();
    }
}