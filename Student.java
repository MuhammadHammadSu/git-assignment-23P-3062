public class Student {
    private String name;
    private String rollNo;
    private double[] marks;

    public Student(String name, String rollNo, double[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public double average() {
        double sum = 0;
        for (double m : marks) {
            sum += m;
        }
        return marks.length == 0 ? 0 : sum / marks.length;
    }

    public char grade() {
        double avg = average();
        if (avg >= 90) return 'A';
        else if (avg >= 70) return 'B';
        else if (avg >= 60) return 'C';
        else if (avg >= 50) return 'D';
        return 'F';
    }
}
