package studentrecord;

public class App {

    public static void main(String[] args) {
        StudentService service = new StudentService();
        service.add(new Student(101, "Arun", 78));
        service.add(new Student(102, "Bhavana", 45));
        service.add(new Student(103, "Charan", 91));

        System.out.println("All students");
        service.all().forEach(System.out::println);

        System.out.println();
        System.out.println("Passed");
        service.passed().forEach(System.out::println);

        System.out.println();
        System.out.println(service.findById(102)
                .map(Student::name)
                .orElse("Not found"));
    }
}
