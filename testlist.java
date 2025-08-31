import java.util.ArrayList;

public class testlist {
    public static void main(String[] args) {
        // 创建ArrayList<Integer>集合，添加 5 个整数元素（如 10、20、30、40、50）
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        System.out.println("初始集合: " + list);

        list.remove(2); // 删除索引为2的元素(30)
        list.set(0, 100); // 将索引为0的元素修改为100

        System.out.println("操作后集合: " + list);

        System.out.println("遍历集合:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println("索引 " + i + ": " + list.get(i));
        }
    }
}
