import java.util.ArrayList;
import java.util.List;

public class Group {
    private final int id;
    private final String title;
    private final List<Student> members = new ArrayList<>();

    public Group(int id, String title) {
        if (id <= 0) throw new IllegalArgumentException("Invalid id");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Invalid title");
        this.id = id;
        this.title = title;
    }

    public int getId() { return id; }

    public String getTitle() { return title; }

    public List<Student> getMembers() { return new ArrayList<>(members); }

    public void addMember(Student s) {
        members.add(s);
    }

    @Override
    public String toString() {
        return "Group{id=" + id + ", title='" + title + "', members=" + members.size() + "}";
    }
}
