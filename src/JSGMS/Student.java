package JSGMS;

public class Student {
    private String name;
    private int subject1, subject2, subject3, total;
    private float average;
    private char grade;

    public Student(String name, int s1, int s2, int s3) {
        this.name = name;
        this.subject1 = s1;
        this.subject2 = s2;
        this.subject3 = s3;
        this.total = s1 + s2 + s3;
        this.average = total / 3f;
        this.grade = calculateGrade();
    }

    private char calculateGrade() {
        if (average >= 90) return 'A';
        else if (average >= 75) return 'B';
        else if (average >= 60) return 'C';
        else if (average >= 40) return 'D';
        else return 'F';
    }

    // Getters
    public String getName() { return name; }
    public int getSubject1() { return subject1; }
    public int getSubject2() { return subject2; }
    public int getSubject3() { return subject3; }
    public int getTotal() { return total; }
    public float getAverage() { return average; }
    public char getGrade() { return grade; }
}

