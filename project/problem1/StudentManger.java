public class StudentManager {
    private int studentCount;
    private Student[] students;

    public int getStudentCount() {
        return studentCount;
    }

    public Student[] getStudents() {
        return students;
    }

    public Student getStudent(int id) {
        for (Student s : students){
            if(s != null)
                if (s.getStudentId() == id)
                    return s;
        }
        return new Student(0, "not found", 0);
    }
    public StudentManager() {
        this.studentCount = 0;
        this.students = new Student[100];
    }

    public void updateStudent(Student updated, int id) {
            for (int i = 0; i < students.length; i++) {
                if(students[i] != null) {
                    if (students[i].getStudentId() == id) {
                        students[i] = updated;
                        return;
                    }
                } else {
                    System.out.println("Not found");
                    return;
                }
            }
        System.out.println("Student Not Found");
    }

    public void addStudent(Student student) {
        if(studentCount < 100) {
            students[studentCount] = student;
            studentCount += 1;
        } else {
            System.out.println("Maximum student were added");
        }
    }
}
