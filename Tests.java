import java.util.List;

public class Tests {

    public static void runAll() {
        testFindByName();
        testFindByAgeRange();
        testAverageAge();
        testGroupFlatMap();
    }

    private static void testFindByName() {
        TestRunner.runTest("StudentRepository findByName", () -> {
            StudentRepository repo = new StudentRepository();
            repo.add(new Student(1, "Alice", 20));
            repo.add(new Student(2, "Bob", 21));
            repo.add(new Student(3, "alice", 22));

            List<Student> result = repo.findByName("alice");
            if (result.size() != 2) {
                throw new Exception("Expected 2, got " + result.size());
            }
        });
    }

    private static void testFindByAgeRange() {
        TestRunner.runTest("StudentRepository findByAgeRange", () -> {
            StudentRepository repo = new StudentRepository();
            repo.add(new Student(1, "A", 18));
            repo.add(new Student(2, "B", 20));
            repo.add(new Student(3, "C", 25));

            List<Student> result = repo.findByAgeRange(19, 25);
            if (result.size() != 2 || result.get(0).getAge() != 20) {
                throw new Exception("Unexpected result");
            }
        });
    }

    private static void testAverageAge() {
        TestRunner.runTest("StudentRepository averageAge", () -> {
            StudentRepository repo = new StudentRepository();
            repo.add(new Student(1, "A", 20));
            repo.add(new Student(2, "B", 22));
            double avg = repo.averageAge();
            if (Math.abs(avg - 21.0) > 0.0001) {
                throw new Exception("Expected 21.0, got " + avg);
            }
        });
    }

    private static void testGroupFlatMap() {
        TestRunner.runTest("GroupRepository flatMap findAllStudents", () -> {
            GroupRepository groupRepo = new GroupRepository();
            Group g1 = new Group(1, "Java");
            g1.addMember(new Student(1, "A", 20));
            g1.addMember(new Student(2, "B", 21));
            Group g2 = new Group(2, "Python");
            g2.addMember(new Student(3, "C", 22));
            groupRepo.add(g1);
            groupRepo.add(g2);

            List<Student> all = groupRepo.findAllStudents();
            if (all.size() != 3) {
                throw new Exception("Expected 3 students, got " + all.size());
            }
        });
    }
}
