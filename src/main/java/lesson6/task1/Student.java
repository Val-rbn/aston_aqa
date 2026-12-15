package lesson6.task1;

import java.util.List;

public class Student {
    private final String name;
    private final String group;
    private int course;
    private final List<Integer> grades;

    public Student(String name, String group,
                   int course, List<Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0;
        }

        double sum = 0;

        for (int i = 0; i < grades.size(); i++) {
            sum = sum + grades.get(i);
        }

        return sum / grades.size();
    }
}

