
public class Student {

    // 1. Private fields
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    // 2. Constructor
    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }

    // 3. Getters
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    // 4. Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    // 5. Add credits
    public void addCredits(int c) {
        if (c > 0) {
            credits += c;
        }
    }

    // 6. Update GPA
    public void updateGPA(double newGPA) {
        if (newGPA >= 0) {
            gpa = newGPA;
        }
    }

    // 7. Check honors
    public boolean isHonors() {
        return gpa >= 3.5;
    }

    // 8. toString method
    @Override
    public String toString() {
        return "Student: " + name +
                ", ID: " + id +
                ", Major: " + major +
                ", GPA: " + gpa +
                ", Credits: " + credits;
    }
}



