import java.util.HashMap;
import java.util.Iterator;

public class Student {
    private String name;
    private HashMap<String, Double> grades;

    public Student(String name) {
        this.name = name;
        this.grades = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public HashMap<String, Double> getGrades() {
        return grades;
    }

    public void addGrade(String subject, double marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks should be between 0-100");
        }
        grades.put(subject.trim(), marks);
    }

    public double getAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        Iterator<Double> it = grades.values().iterator();
        while (it.hasNext()) {
            sum += it.next();
        }
        return sum / grades.size();
    }

    public double getHighest() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        Iterator<Double> it = grades.values().iterator();
        double max = it.next();
        while (it.hasNext()) {
            double mark = it.next();
            if (mark > max) {
                max = mark;
            }
        }
        return max;
    }

    public double getLowest() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        Iterator<Double> it = grades.values().iterator();
        double min = it.next();
        while (it.hasNext()) {
            double mark = it.next();
            if (mark < min) {
                min = mark;
            }
        }
        return min;
    }

    @Override
    public String toString() {
        return String.format("%s | Grades: %s | Avg: %.2f | High: %.2f | Low: %.2f",
                name, grades, getAverage(), getHighest(), getLowest());
    }
}
