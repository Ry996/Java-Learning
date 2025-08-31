import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class testMap {
    public static void main(String[] args) {
        // 1）创建HashMap<String, String>，添加 3 组键值对
        Map<String, String> userMap = new HashMap<>();
        userMap.put("zhangsan", "123");
        userMap.put("lisi", "456");
        userMap.put("wangwu", "789");
        
        // 打印初始Map
        System.out.println("初始用户信息: " + userMap);
        
        // 2）查询 "lisi" 对应的密码并打印
        String password = userMap.get("lisi");
        System.out.println("lisi的密码是: " + password);
        
        // 3）删除 "zhangsan" 对应的键值对
        userMap.remove("zhangsan");
        System.out.println("删除zhangsan后: " + userMap);
        
        // 使用entrySet()遍历剩余的键值对
        System.out.println("使用entrySet遍历剩余键值对:");
        Set<Map.Entry<String, String>> entrySet = userMap.entrySet();
        for (Map.Entry<String, String> entry : entrySet) {
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println("用户名: " + key + " -> 密码: " + value);
        }
    }
}
