public class Main {

    public static void main(String[] args) {
        System.out.println("=== Part 1: Students ===");
        Student s1 = new Student("Aruzhan Tnaliyeva", "S001", "Computer Science");
        Student s2 = new Student("Alikhan Tulegenov", "S002", "Mathematics");
        Student s3 = new Student("Alua Askhat", "S003", "Physics");
        Student s4 = new Student("Amir Utezhanov", "S004", "Computer Science");
        Student s5 = new Student("Gulnafis Serikova", "S005", "Biology");

        s1.updateGPA(3.8);
        s1.addCredits(90);
        s2.updateGPA(3.2);
        s2.addCredits(60);
        s3.updateGPA(3.6);
        s3.addCredits(75);
        s4.updateGPA(2.9);
        s4.addCredits(45);
        s5.updateGPA(3.5);
        s5.addCredits(100);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        System.out.println("\n=== Course ===");
        Course course = new Course("Object-Oriented Programming", "Dr. Ivanov", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);

        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());

        System.out.println("\n=== Part 2: Array processing ===");
        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("Top student (highest GPA): " + getTopStudent(students));
        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));

        System.out.println("\n=== Error handling demo ===");
        try {
            course.addStudent(s1, 10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            s1.updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            s1.addCredits(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    static Student getTopStudent(Student[] arr) {
        if (arr == null) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGPA() > top.getGPA())) {
                top = s;
            }
        }
        return top;
    }


    static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }
    static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}