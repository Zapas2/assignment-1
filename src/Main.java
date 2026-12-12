public class Main {

    public static void main(String[] args) {
        Student s1 = new Student("Masha Mashova", "24B101", "Computer Science");
        Student s2 = new Student("Misha Mishova", "24B102", "Big Data Analysis");
        Student s3 = new Student("Mosha Moshova", "24B103", "Software Engineering");
        Student s4 = new Student("Mesha Meshova", "24B104", "Big Data Analysis");
        Student s5 = new Student("Musho Mushova", "24B105", "Cybersecurity");

        s1.updateGPA(3.2);
        s1.addCredits(48);
        s2.updateGPA(3.8);
        s2.addCredits(64);
        s3.updateGPA(2.9);
        s3.addCredits(36);
        s4.updateGPA(3.6);
        s4.addCredits(70);
        s5.updateGPA(3.4);
        s5.addCredits(55);

        // testing invalid data
        s4.updateGPA(5.0);
        s2.addCredits(-10);

        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("=== All students ===");
        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("\n=== Course ===");
        Course course = new Course("Object-Oriented Programming", "Dr. Smith", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        course.addStudent(s1, 10); // wrong index on purpose

        System.out.println(course);
        System.out.println("Highest credit student: " + course.highestCreditStudent());
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());

        System.out.println("\n=== Array processing ===");
        System.out.println("Top student: " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            total += s.getCredits();
        }
        return total;
    }
}
