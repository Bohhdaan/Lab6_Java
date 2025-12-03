import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Stream;

public class GenericRepository<T> {
    protected final List<T> items = new ArrayList<>();
    protected final IdentityExtractor<T> identityExtractor;
    protected final Logger logger = LoggerService.getLogger();

    public GenericRepository(IdentityExtractor<T> identityExtractor) {
        this.identityExtractor = identityExtractor;
    }

    public void add(T item) {
        items.add(item);
        logger.info("Added: " + item);
    }

    public void addAll(List<T> list) {
        items.addAll(list);
        logger.info("Added list, size=" + list.size());
    }

    public boolean remove(T item) {
        boolean result = items.remove(item);
        logger.info("Removed: " + item + ", result=" + result);
        return result;
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public int size() {
        return items.size();
    }

    public T findByIdentity(String id) {
        return items.stream()
                .filter(i -> identityExtractor.extract(i).equals(id))
                .findFirst()
                .orElse(null);
    }

    public Stream<T> stream() {
        return items.stream();
    }

    public Stream<T> parallelStream() {
        return items.parallelStream();
    }
}
