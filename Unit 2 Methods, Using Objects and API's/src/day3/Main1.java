package day3;

public class Main1 {
    public static void main(String[] args) {
        Teacher mrsmith = new Teacher("Mr. Smith", "Math", 10);
        Student john = new Student("John", 85, 0.95);
        Student jane = new Student("Jane", 90, 0.98);
        Course mathCourse = new Course("Algebra", mrsmith);
        mathCourse.addStudent(john);
        mathCourse.addStudent(jane);
        mathCourse.startClass();
        mrsmith.assignGrade(john, 85);
        mrsmith.assignGrade(jane, 90);
        john.attendClass();
        jane.attendClass();
        mathCourse.printCourseRoster();
        john.graduate();
        jane.graduate();
    
    }
}
