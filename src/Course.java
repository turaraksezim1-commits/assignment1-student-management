public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }
    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length) {
            students[index] = s;
        }
    }
    public double courseAverageGPA() {
        double total = 0.0;
        int count = 0;

        for (Student student : students) {
            if (student != null) {
                total += student.getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return total / count;
    }
    public Student highestCreditStudent() {
        Student highest = null;

        for (Student student : students) {
            if (student != null) {
                if (highest == null ||
                        student.getCredits() > highest.getCredits()) {
                    highest = student;
                }
            }
        }

        return highest;
    }
    @Override
    public String toString() {
        return "Course{" +
                "courseName='" + courseName + '\'' +
                ", instructor='" + instructor + '\'' +
                ", averageGPA=" + courseAverageGPA() +
                ", studentsCount=" + students.length +
                '}';
    }

}