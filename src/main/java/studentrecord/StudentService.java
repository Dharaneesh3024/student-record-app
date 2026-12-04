package studentrecord;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentService {

    public static final int PASS_MARK = 40;

    private final List<Student> students = new ArrayList<>();

    public void add(Student student) {
        students.add(student);
    }

    public List<Student> all() {
        return List.copyOf(students);
    }

    public Optional<Student> findById(int id) {
        return students.stream()
                .filter(s -> s.id() == id)
                .findFirst();
    }

    public List<Student> passed() {
        return students.stream()
                .filter(s -> s.marks() >= PASS_MARK)
                .toList();
    }
}
