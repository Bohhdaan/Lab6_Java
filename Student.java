public class Student {
    private final int id;
    private final String name;
    private final int age;

    public Student(int id, String name, int age) {
        if (id <= 0) throw new IllegalArgumentException("Invalid id");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Invalid name");
        if (age < 5 || age > 120) throw new IllegalArgumentException("Invalid age");
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public int getAge() { return age; }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', age=" + age + "}";
    }
}
