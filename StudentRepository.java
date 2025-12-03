import java.util.Comparator;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class StudentRepository extends GenericRepository<Student> {
    private final Logger log = LoggerService.getLogger();

    public StudentRepository() {
        super(s -> String.valueOf(s.getId()));
    }

    public List<Student> findByName(String name) {
        log.info("findByName: " + name);
        return stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    public List<Student> findByAgeRange(int min, int max) {
        log.info("findByAgeRange: " + min + "-" + max);
        return stream()
                .filter(s -> s.getAge() >= min && s.getAge() <= max)
                .sorted(Comparator.comparingInt(Student::getAge))
                .collect(Collectors.toList());
    }

    public List<String> getAllNamesUppercase() {
        log.info("getAllNamesUppercase");
        return stream()
                .map(Student::getName)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
    }

    public double averageAge() {
        log.info("averageAge");
        return stream()
                .mapToInt(Student::getAge)
                .average()
                .orElse(0.0);
    }
}
