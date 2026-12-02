
import java.util.*;

public class MemoryLab {

    // Used for StackOverflowError experiment
    static int recursionDepth = 0;

    // Student POJO
    static class Student {
        private final int id;
        private final String name;
        private final int age;
        private final double marks;

        public Student(int id, String name, int age, double marks) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.marks = marks;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public double getMarks() {
            return marks;
        }

        @Override
        public String toString() {
            return "Student{id=" + id
                    + ", name='" + name + '\''
                    + ", age=" + age
                    + ", marks=" + marks + '}';
        }
    }


    // Fixed StudentService
    static class StudentService {

        private final Map<Integer, Student> students = new HashMap<>();

        public void addStudent(Student student) {

            if (student == null) {
                throw new IllegalArgumentException(
                        "Student cannot be null"
                );
            }

            if (student.getId() <= 0) {
                throw new IllegalArgumentException(
                        "Student ID must be positive"
                );
            }

            if (student.getName() == null
                    || student.getName().trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Student name cannot be empty"
                );
            }

            if (student.getAge() < 16 || student.getAge() > 100) {
                throw new IllegalArgumentException(
                        "Invalid student age"
                );
            }

            if (student.getMarks() < 0 || student.getMarks() > 100
                    || Double.isNaN(student.getMarks())
                    || Double.isInfinite(student.getMarks())) {
                throw new IllegalArgumentException(
                        "Marks must be between 0 and 100"
                );
            }

            if (students.containsKey(student.getId())) {
                throw new IllegalArgumentException(
                        "Duplicate student ID"
                );
            }

            students.put(student.getId(), student);
        }

        public Student findStudent(int id) {
            return students.get(id);
        }

        public Student findByName(String name) {

            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Search name cannot be empty"
                );
            }

            for (Student student : students.values()) {
                if (student.getName().equalsIgnoreCase(name.trim())) {
                    return student;
                }
            }

            return null;
        }

        public List<Student> getAllStudents() {
            return new ArrayList<>(students.values());
        }
    }


    // Stack overflow experiment
    static void recursiveMethod() {
        recursionDepth++;
        recursiveMethod();
    }

    static void stackExperiment() {

        System.out.println("\n1. STACK OVERFLOW EXPERIMENT");

        recursionDepth = 0;

        try {
            recursiveMethod();
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError occurred!");
            System.out.println("Approximate recursive calls: "
                    + recursionDepth);
        }
    }


    // Heap memory experiment
    static void heapExperiment() {

        System.out.println("\n2. OUT OF MEMORY EXPERIMENT");

        List<byte[]> memoryBlocks = new ArrayList<>();
        int allocatedMB = 0;

        try {
            while (true) {
                memoryBlocks.add(new byte[1024 * 1024]);
                allocatedMB++;
            }
        } catch (OutOfMemoryError e) {
            System.out.println("OutOfMemoryError occurred!");
            System.out.println("Allocated approximately "
                    + allocatedMB + " MB");
        } finally {
            memoryBlocks.clear();
        }
    }


    // String concatenation experiment
    static void stringExperiment() {

        System.out.println("\n3. STRING PERFORMANCE");

        int count = 20000;

        long start = System.nanoTime();

        String result1 = "";

        for (int i = 0; i < count; i++) {
            result1 += "A";
        }

        long stringTime = System.nanoTime() - start;

        start = System.nanoTime();

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < count; i++) {
            builder.append("A");
        }

        String result2 = builder.toString();

        long builderTime = System.nanoTime() - start;

        System.out.println("String += time: " + stringTime + " ns");
        System.out.println("StringBuilder time: " + builderTime + " ns");

        System.out.println("String lengths: "
                + result1.length() + ", " + result2.length());
    }


    // Integer cache experiment
    static void integerCacheExperiment() {

        System.out.println("\n4. INTEGER CACHE PITFALL");

        Integer a = 127;
        Integer b = 127;

        Integer x = 128;
        Integer y = 128;

        System.out.println("a == b: " + (a == b));
        System.out.println("x == y: " + (x == y));

        System.out.println("x.equals(y): " + x.equals(y));

        System.out.println("Correct comparison: use equals() "
                + "for Integer values.");
    }


    // GC experiment
    static void gcExperiment() {

        System.out.println("\n5. GARBAGE COLLECTION EXPERIMENT");

        for (int i = 0; i < 10; i++) {

            byte[] data = new byte[2 * 1024 * 1024];

            System.out.println("Created 2 MB object: " + (i + 1));

            data = null;
        }

        System.gc();

        System.out.println("GC request completed.");
        System.out.println("Check JVM GC logs for collection details.");
    }


    // Prompt and Review Drill
    static void promptReviewDrill() {

        System.out.println("\n6. PROMPT AND REVIEW DRILL");

        String vaguePrompt =
                "Create a Student class.";

        String specificPrompt =
                "Create an immutable Student POJO with private final "
                + "fields id, name, age and marks. Include a constructor, "
                + "getters and toString(). Do not allow invalid values.";

        System.out.println("\nVAGUE PROMPT:");
        System.out.println(vaguePrompt);

        System.out.println("\nSPECIFIC PROMPT:");
        System.out.println(specificPrompt);

        System.out.println("\nSTUDENT POJO:");

        Student student = new Student(
                101, "Priya", 21, 92.5
        );

        System.out.println(student);


        // Review and fix at least 5 StudentService issues
        System.out.println("\nSTUDENTSERVICE ISSUE REVIEW:");

        List<String> issuesAndFixes = Arrays.asList(
                "1. Null student accepted -> Added null validation.",
                "2. Duplicate IDs allowed -> Added containsKey check.",
                "3. Invalid age accepted -> Added age range validation.",
                "4. Invalid marks accepted -> Added marks range validation.",
                "5. Empty student name accepted -> Added blank-name validation.",
                "6. Case-sensitive name search -> Used equalsIgnoreCase().",
                "7. Internal collection exposed -> Return a defensive copy."
        );

        for (String issue : issuesAndFixes) {
            System.out.println(issue);
        }


        // Test the corrected StudentService
        System.out.println("\nTESTING FIXED STUDENTSERVICE:");

        StudentService service = new StudentService();

        service.addStudent(student);

        service.addStudent(
                new Student(102, "Arun", 22, 85.0)
        );

        System.out.println("Find by ID: "
                + service.findStudent(101));

        System.out.println("Find by name: "
                + service.findByName("PRIYA"));

        System.out.println("All students: "
                + service.getAllStudents());

        try {
            service.addStudent(
                    new Student(101, "Duplicate", 22, 80)
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Validation test: " + e.getMessage());
        }
    }


    public static void main(String[] args) {

        String mode = args.length > 0 ? args[0] : "all";

        switch (mode.toLowerCase()) {

            case "stack":
                stackExperiment();
                break;

            case "heap":
                heapExperiment();
                break;

            case "gc":
                gcExperiment();
                break;

            case "all":
                stackExperiment();
                stringExperiment();
                integerCacheExperiment();
                promptReviewDrill();
                break;

            default:
                System.out.println(
                        "Use: all, stack, heap or gc"
                );
        }
    }
}
