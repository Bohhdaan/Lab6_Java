import java.util.List;
import java.util.logging.Logger;

public class Main {

    public static void main(String[] args) {

        Logger log = LoggerService.getLogger();

        StudentRepository studentRepo = new StudentRepository();
        GroupRepository groupRepo = new GroupRepository();

        studentRepo.add(new Student(1, "Alice", 20));
        studentRepo.add(new Student(2, "Bob", 22));
        studentRepo.add(new Student(3, "Charlie", 23));

        groupRepo.add(new Group(1, "Java Group"));
        groupRepo.add(new Group(2, "Algorithms"));
        groupRepo.add(new Group(3, "Databases"));

        log.info("== findByName(\"alice\") ==");
        List<Student> alice = studentRepo.findByName("alice");
        alice.forEach(s -> log.info(s.toString()));

        log.info("== findByAgeRange 20–23 ==");
        List<Student> ageRange = studentRepo.findByAgeRange(20, 23);
        ageRange.forEach(s -> log.info(s.toString()));

        log.info("== getAllNamesUppercase ==");
        studentRepo.getAllNamesUppercase().forEach(n -> log.info("Name: " + n));

        log.info("Average age: " + studentRepo.averageAge());

        log.info("== findByTitleContains \"java\" ==");
        groupRepo.findByTitleContains("java").forEach(g -> log.info(g.toString()));

        log.info("== all students from groups (flatMap) ==");
        groupRepo.findAllStudents().forEach(s -> log.info(s.toString()));

        compareStreamVsParallel(studentRepo);

        log.info("== Running tests ==");
        Tests.runAll();
    }

    private static void compareStreamVsParallel(StudentRepository repo) {

        Logger log = LoggerService.getLogger();

        long start1 = System.currentTimeMillis();
        long sum1 = repo.getAll().stream()
                .mapToInt(Student::getAge)
                .sum();
        long time1 = System.currentTimeMillis() - start1;

        long start2 = System.currentTimeMillis();
        long sum2 = repo.getAll().parallelStream()
                .mapToInt(Student::getAge)
                .sum();
        long time2 = System.currentTimeMillis() - start2;

        log.info("Normal stream time: " + time1 + " ms, sum=" + sum1);
        log.info("Parallel stream time: " + time2 + " ms, sum=" + sum2);
    }
}
