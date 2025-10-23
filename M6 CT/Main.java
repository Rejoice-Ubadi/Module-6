import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(103, "Alice", "California"));
        students.add(new Student(107, "David", "Texas"));
        students.add(new Student(101, "Ben", "Florida"));
        students.add(new Student(110, "Grace", "New York"));
        students.add(new Student(104, "Cynthia", "Illinois"));
        students.add(new Student(109, "Emma", "Ohio"));
        students.add(new Student(102, "Frank", "Arizona"));
        students.add(new Student(108, "Hannah", "Georgia"));
        students.add(new Student(106, "Ife", "Washington"));
        students.add(new Student(105, "John", "Nevada"));

        Comparator<Student> nameComparator = new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return s1.name.compareToIgnoreCase(s2.name);
            }
        };

        Comparator<Student> rollNoComparator = new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return Integer.compare(s1.rollno, s2.rollno);
            }
        };

        
        System.out.println("Before sorting by name:");
        for (Student s : students)
            System.out.println(s);

        SelectionSort.selectionSort(students, nameComparator);
        System.out.println("\nAfter sorting by name:");
        for (Student s : students)
            System.out.println(s);

       
        SelectionSort.selectionSort(students, rollNoComparator);
        System.out.println("\nAfter sorting by roll number:");
        for (Student s : students)
            System.out.println(s);
    }
}
