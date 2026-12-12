public class Student {
    private int studentId;
    private String studentName;
    private Subject[] studentGrades;
    private double avg = 0;

    public Student(int id, String name, int subjects) {
        studentId = id;
        studentName = name;
        studentGrades = new Subject[subjects];
    }

    public Subject[] getStudentGrades() {
        return studentGrades;
    }

    public void setStudentGrades(Subject[] studentGrades) {
        this.studentGrades = studentGrades;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public double calcAvg() {
        double sum = 0;
        for(Subject s: studentGrades)
            sum += s.getGrade();
        avg = sum / studentGrades.length;
        return avg;
    }
    public char getAvgLetterGrade() {
        double avg = calcAvg();
        if (avg >= 90)
            return 'A';
        else if (avg >= 80)
            return 'B';
        else if (avg >= 70)
            return 'C';
        else if (avg >= 60)
            return 'D';
        else
            return 'F';
    }
    public void displayStudent() {
        System.out.println("Student name: " + studentName + " ID: " + studentId + "\n" + "Grades:- ");
        for(Subject s: studentGrades) {
            if(s != null)
                System.out.println("    Subject: " + s.getName() + " Grade: " + s.getGrade() + " (" + s.getLetterGrade() + ")");
        }
    }
}
