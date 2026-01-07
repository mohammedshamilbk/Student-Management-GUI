public class Student {
    private String id;
    private String name;
    private int age;
    private String course;
    
    // Constructor
    public Student(String id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }
    
    // Getters
    public String getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public String getCourse() {
        return course;
    }
    
    // Setters
    public void setId(String id) {
        this.id = id;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public void setCourse(String course) {
        this.course = course;
    }
    
    // Convert student to file string format (CSV)
    public String toFileString() {
        return id + "," + name + "," + age + "," + course;
    }
    
    // Create student from file string
    public static Student fromFileString(String line) {
        String[] parts = line.split(",");
        return new Student(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3]);
    }
    
    // Override toString for display
    @Override
    public String toString() {
        return "Student{id='" + id + "', name='" + name + "', age=" + age + ", course='" + course + "'}";
    }
}
