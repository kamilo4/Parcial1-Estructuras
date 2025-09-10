// Class that represents a student with all attributes
public class Student {
    int age;
    int semester;
    int socioEconomicStratum;
    int coursesCompleted;
    int coursesPending;
    String program;
    int programId;

    // Constructor
    public Student(int age, int semester, int socioEconomicStratum, int coursesCompleted, int coursesPending, String program, int programId) {
        this.age = age;
        this.semester = semester;
        this.socioEconomicStratum = socioEconomicStratum;
        this.coursesCompleted = coursesCompleted;
        this.coursesPending = coursesPending;
        this.program = program;
        this.programId = programId;
    }

    // Method to print student info
    public void printStudent() {
        System.out.println("Age: " + age + ", Semester: " + semester + ", Stratum: " + socioEconomicStratum +
                ", Completed: " + coursesCompleted + ", Pending: " + coursesPending +
                ", Program: " + program + ", ProgramId: " + programId);
    }
}
