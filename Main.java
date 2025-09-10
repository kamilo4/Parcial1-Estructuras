// Main class to test all algorithms
public class Main {
    public static void main(String[] args) {
        // Create dataset with 10 students
        Student[] students = {
                new Student(20, 3, 2, 12, 3, "Computer Science", 101),
                new Student(22, 5, 3, 20, 2, "Engineering", 102),
                new Student(19, 1, 1, 5, 8, "Mathematics", 103),
                new Student(25, 8, 4, 30, 1, "Medicine", 104),
                new Student(21, 4, 2, 15, 5, "Law", 105),
                new Student(23, 7, 5, 28, 2, "Psychology", 106),
                new Student(18, 1, 1, 4, 9, "Economics", 107),
                new Student(24, 9, 6, 35, 1, "Architecture", 108),
                new Student(26, 10, 5, 40, 0, "Nursing", 109),
                new Student(20, 2, 2, 10, 6, "Biology", 110)
        };

        System.out.println("=== Original List ===");
        for (Student s : students) s.printStudent();

        // Bubble Sort by Age
        SortingAlgorithms.bubbleSortByAge(students);
        System.out.println("\n=== After Bubble Sort by Age (ASC) ===");
        for (Student s : students) s.printStudent();

        // Selection Sort by Semester
        SortingAlgorithms.selectionSortBySemester(students);
        System.out.println("\n=== After Selection Sort by Semester (DESC) ===");
        for (Student s : students) s.printStudent();

        // Linear Search by ProgramId
        int searchProgramId = 105;
        Student foundById = SearchAlgorithms.linearSearchByProgramId(students, searchProgramId);
        System.out.println("\n=== Linear Search by ProgramId " + searchProgramId + " ===");
        if (foundById != null) foundById.printStudent();
        else System.out.println("Student not found.");

        // Binary Search by Age
        SortingAlgorithms.bubbleSortByAge(students); // must be sorted by Age first
        int searchAge = 21;
        Student foundByAge = SearchAlgorithms.binarySearchByAge(students, searchAge);
        System.out.println("\n=== Binary Search by Age " + searchAge + " ===");
        if (foundByAge != null) foundByAge.printStudent();
        else System.out.println("Student not found.");
    }
}

