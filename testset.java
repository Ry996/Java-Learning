import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

// Student类，包含id和name属性
class Student {
    private int id;
    private String name;
    
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
    
    // 重写equals方法，确保id相同的学生对象被视为重复元素
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id;
    }
    
    // 重写hashCode方法，确保id相同的学生对象被视为重复元素
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

public class testset {
    public static void main(String[] args) {
        // 创建HashSet<Student>集合
        Set<Student> studentSet = new HashSet<>();
        
        // 添加3个id不同的学生
        studentSet.add(new Student(1, "张三"));
        studentSet.add(new Student(2, "李四"));
        studentSet.add(new Student(3, "王五"));
        
        // 添加1个id重复的学生（与第一个学生id相同，但名字不同）
        studentSet.add(new Student(1, "赵六"));
        
        // 遍历集合并观察结果
        System.out.println("HashSet中的学生：");
        for (Student student : studentSet) {
            System.out.println(student);
        }
        
        System.out.println("集合大小: " + studentSet.size());
    }
}
