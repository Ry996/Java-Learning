import java.util.Map;
import java.util.TreeMap;

public class testTree {
    public static void main(String[] args) {
        // 1）创建TreeMap，键为学生成绩（Integer），值为学生姓名（String）
        Map<Integer, String> studentMap = new TreeMap<>();
        
        // 2）向集合中添加 5 组数据
        studentMap.put(85, "鸣人");
        studentMap.put(92, "佐助");
        studentMap.put(78, "小樱");
        studentMap.put(96, "雏田");
        studentMap.put(88, "斑");
        
        // 打印原始数据
        System.out.println("学生成绩信息: " + studentMap);
        
        // 3）利用TreeMap的自然排序功能，按成绩升序遍历并打印
        System.out.println("按成绩升序排列:");
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            Integer score = entry.getKey();
            String name = entry.getValue();
            System.out.println(score + " - " + name);
        }
    }
}
