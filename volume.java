import java.util.Scanner;

public class volume {
    public static void main(String[] args) {
        // 创建Scanner对象用于读取控制台输入
        Scanner input = new Scanner(System.in);
        
        // 提示用户输入半径和高
        System.out.print("Enter the radius and length of a cylinder: ");
        double radius = input.nextDouble();
        double length = input.nextDouble();
        
        // 计算面积: 面积 = 半径 × 半径 × π
        double area = radius * radius * Math.PI;
        
        // 计算体积: 体积 = 面积 × 高
        double volume = area * length;
        
        // 显示结果
        System.out.println("The area is " + area);
        System.out.println("The volume is " + volume);
    }
}
