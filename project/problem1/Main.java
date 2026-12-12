import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int input;
        do {
            System.out.println("========== Student Grade Management ==========\n" +
                    "1. Add new student\n" +
                    "2. Enter grades for a student\n" +
                    "3. Calculate averages for all students\n" +
                    "4. Display all students\n" +
                    "5. Search for a student by ID\n" +
                    "0. Exit ");
            System.out.print("Choose an option: ");
            input = scanner.nextInt();

            if (input == 1) {
                System.out.print("Enter student id: ");
                int id = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter student name: ");
                String name = scanner.nextLine();

                System.out.print("Enter the number of subjects: ");
                int numOfSubjects = scanner.nextInt();

                Student student = new Student(id, name, numOfSubjects);
                manager.addStudent(student);
                System.out.println("Student Added !");
            }
            else if (input == 2) {
                System.out.print("Enter student id: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                Student student = manager.getStudent(id);

                int numOfSubjects = student.getStudentGrades().length;
                Subject[] subjects = new Subject[numOfSubjects];
                for (int i = 0; i < numOfSubjects; i++) {
                    System.out.print("Enter the subject " + (i+1) + " name: ");
                    String subjectName = scanner.nextLine();

                    System.out.print("Enter the student  " + (i+1) + " grade: ");
                    double grade = scanner.nextDouble();
                    scanner.nextLine();

                    Subject subject = new Subject(subjectName, grade);
                    subjects[i] = subject;
                }
                student.setStudentGrades(subjects);
                manager.updateStudent(student, id);
            }
            else if(input == 3) {
                double sum = 0;
                int count = 0;

                Student[] students = manager.getStudents();
                for (Student student : students) {
                    if (student != null) {
                        sum += student.calcAvg();
                        count++;
                    } else
                        break;
                }
                double avg = count > 0 ? sum/count : 0;
                System.out.println("Avg for all students: " + avg);
            }
            else if(input == 4) {
                Student[] students = manager.getStudents();
                for (Student student : students) {
                    if (student != null)
                        student.displayStudent();
                    else
                        break;
                }
            }
            else if(input == 5) {
                System.out.print("Enter student id: ");
                int id = scanner.nextInt();
                manager.getStudent(id).displayStudent();
            }

        } while (input != 0);
        System.out.println("Exiting program... Bye");

    }

}
