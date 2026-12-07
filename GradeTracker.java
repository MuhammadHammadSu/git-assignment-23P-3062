public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Ali", "23P-0001", new double[] {85, 90, 78}),
            new Student("Sara", "23P-0002", new double[] {92, 88, 95}),
            new Student("Usman", "23P-0003", new double[] {65, 70, 58})
        };

        for (Student s : students) {
            System.out.printf("%s (%s) average: %.2f%n", s.getName(), s.getRollNo(), s.average());
        }
    }
}
