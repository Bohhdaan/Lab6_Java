import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class GroupRepository extends GenericRepository<Group> {
    private final Logger log = LoggerService.getLogger();

    public GroupRepository() {
        super(g -> String.valueOf(g.getId()));
    }

    public List<Group> findByTitleContains(String part) {
        log.info("findByTitleContains: " + part);
        return stream()
                .filter(g -> g.getTitle().toLowerCase().contains(part.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Student> findAllStudents() {
        log.info("findAllStudents via flatMap");
        return stream()
                .flatMap(g -> g.getMembers().stream())
                .collect(Collectors.toList());
    }
}
