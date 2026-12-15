
public class Main {

    // Find student with highest GPA
    public static Student getTopStudent(Student[] arr) {
        Student topStudent = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != null &&
                    arr[i].getGpa() > topStudent.getGpa()) {
                topStudent = arr[i];
            }
        }

        return topStudent;
    }

    // Count honors students
    public static int countHonors(Student[] arr) {
        int count = 0;

        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }

        return count;
    }

    // Calculate total credits
    public static int totalCredits(Student[] arr) {
        int total = 0;

        for (Student student : arr) {
            if (student != null) {
                total += student.getCredits();
            }
        }

        return total;
    }

    public static void main(String[] args) {

        // Create five students
        Student s1 = new Student("Ali", "101", "Computer Science");
        Student s2 = new Student("Aisha", "102", "IT");
        Student s3 = new Student("Daniyar", "103", "Software Engineering");
        Student s4 = new Student("Madina", "104", "Information Systems");
        Student s5 = new Student("Arman", "105", "Computer Science");

        // Update GPA
        s1.updateGPA(3.8);
        s2.updateGPA(3.2);
        s3.updateGPA(3.6);
        s4.updateGPA(3.9);
        s5.updateGPA(2.8);

        // Add credits
        s1.addCredits(60);
        s2.addCredits(45);
        s3.addCredits(70);
        s4.addCredits(55);
        s5.addCredits(40);

        // Create student array
        Student[] students = {s1, s2, s3, s4, s5};

        // Print all students
        System.out.println("===== STUDENT INFORMATION =====");

        for (Student student : students) {
            System.out.println(student);
            System.out.println("-------------------------");
        }

        // Array processing
        System.out.println("\n===== STUDENT STATISTICS =====");

        System.out.println("Top student: " +
                getTopStudent(students).getName());

        System.out.println("Honors students: " +
                countHonors(students));

        System.out.println("Total credits: " +
                totalCredits(students));
    }
}
