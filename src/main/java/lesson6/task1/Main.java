package lesson6.task1;

import java.util.*;

public class Main {
    public static Set<Student> createStudents() {
        Set<Student> students = new HashSet<>();

        //  Первый студент
        List<Integer> grades1 = new ArrayList<>();
        grades1.add(5);
        grades1.add(4);
        grades1.add(4);

        Student student1 = new Student("Мария", "111", 1, grades1);
        students.add(student1);

        //  Второй студент
        List<Integer> grades2 = new ArrayList<>();
        grades2.add(4);
        grades2.add(4);
        grades2.add(3);

        Student student2 = new Student("Иван", "101", 1, grades2);
        students.add(student2);

        //  Третий студент
        List<Integer> grades3 = new ArrayList<>();
        grades3.add(2);
        grades3.add(3);
        grades3.add(3);

        Student student3 = new Student("Ольга", "111", 1, grades3);
        students.add(student3);

        //  Четвертый студент
        List<Integer> grades4 = new ArrayList<>();
        grades4.add(3);
        grades4.add(3);
        grades4.add(3);

        Student student4 = new Student("Анна", "112", 1, grades4);
        students.add(student4);

        return students;
    }

    public static void removeStudents(Set<Student> students) {
        for (Iterator<Student> iterator = students.iterator();
             iterator.hasNext(); ) {
            Student student = iterator.next();
            if (student.getAverageGrade() < 3) {
                iterator.remove();
            }
        }
    }

    public static void promoteStudents(Set<Student> students) {
        for (Iterator<Student> iterator = students.iterator();
             iterator.hasNext(); ) {
            Student student = iterator.next();
            if (student.getAverageGrade() >= 3) {
                int nextCourse = student.getCourse() + 1;
                student.setCourse(nextCourse);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        for (Iterator<Student> iterator = students.iterator();
             iterator.hasNext(); ) {
            Student student = iterator.next();
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }

    public static void main(String[] args) {
        Set<Student> students = createStudents();

        removeStudents(students);
        promoteStudents(students);
        printStudents(students, 2);
    }
}


