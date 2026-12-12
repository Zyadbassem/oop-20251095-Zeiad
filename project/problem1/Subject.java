public class Subject {
    private final String name;
    private final double grade;

    public Subject(String n, double g) {
        name = n;
        grade = g;
    }

    @Override
    public String toString() {
        return "Subject: " + name + " Grade: " + grade;
    }

    public double getGrade() {
        return grade;
    }

    public String getName() {
        return name;
    }

    public char getLetterGrade() {
        if (grade >= 90)
            return 'A';
        else if (grade >= 80)
            return 'B';
        else if (grade >= 70)
            return 'C';
        else if (grade >= 60)
            return 'D';
        else
            return 'F';
    }


}
