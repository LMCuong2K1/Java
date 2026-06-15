import java.util.Objects;

public class Student {
    private String fullName;
    private String id;
    private int age;
    private float GPA;

    public Student(String fullName, String id, int age, float GPA) {
        this.fullName = fullName;
        this.id = id;
        this.age = age;
        this.GPA = GPA;
    }

    public Student() {
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public float getGPA() {
        return GPA;
    }

    public void setGPA(float GPA) {
        this.GPA = GPA;
    }

    @Override
    public String toString() {
        return "Student { " +
                "fullName='" + fullName + '\'' +
                ", id='" + id + '\'' +
                ", age=" + age +
                ", GPA=" + GPA +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age && Float.compare(GPA, student.GPA) == 0 && Objects.equals(fullName, student.fullName) && Objects.equals(id, student.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, id, age, GPA);
    }
}
