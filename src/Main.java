public class Main {
    public static void Main(String[] args) {

        Student s1 = new Student("Ali", "S001", "IT");
        Student s2 = new Student("Aruzhan", "S002", "Math");
        Student s3 = new Student("Dias", "S003", "Computer Science");
        Student s4 = new Student("Amina", "S004", "Design");
        Student s5 = new Student("Askar", "S005", "IT");

        s1.updateGPA(3.8);
        s2.updateGPA(3.2);
        s3.updateGPA(3.9);
        s4.updateGPA(3.5);
        s5.updateGPA(2.9);

        s1.addCredits(30);
        s2.addCredits(25);
        s3.addCredits(40);
        s4.addCredits(35);
        s5.addCredits(20);

        Student[] students = {s1, s2, s3, s4, s5};

        for (Student student : students) {
            System.out.println(student);
        }

        Course course = new Course("Java Programming", "Mr. Smith", 5);

        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n" + course);

        System.out.println("Highest credit student: "
                + course.highestCreditStudent());

        System.out.println("Average GPA: "
                + course.courseAverageGPA());
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];

        for (Student student : arr) {
            if (student.getGpa() > top.getGpa()) {
                top = student;
            }
        }

        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;

        for (Student student : arr) {
            if (student.isHonors()) {
                count++;
            }
        }

        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;

        for (Student student : arr) {
            total += student.getCredits();
        }

        return total;
    }
}