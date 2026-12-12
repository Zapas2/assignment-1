public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        updateGPA(gpa);
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    // adds credits to the student
    public void addCredits(int c) {
        if (c < 0) {
            System.out.println("Credits can't be negative");
            return;
        }
        credits += c;
    }

    // gpa must be between 0 and 4
    public void updateGPA(double newGPA) {
        if (newGPA < 0 || newGPA > 4.0) {
            System.out.println("Invalid GPA: " + newGPA);
            return;
        }
        gpa = newGPA;
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    @Override
    public String toString() {
        return "Student{name=" + name + ", id=" + id + ", major=" + major
                + ", gpa=" + gpa + ", credits=" + credits + "}";
    }
}
