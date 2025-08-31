import java.util.Scanner;

public class degree {
    public static void main(String[] args) {
        // 创建Scanner对象用于读取控制台输入
        Scanner input = new Scanner(System.in);
        
        // 提示用户输入摄氏温度
        System.out.print("Enter a degree in Celsius: ");
        double celsius = input.nextDouble();
        
        // 使用公式将摄氏温度转换为华氏温度
        // 华氏温度 = (9/5) * 摄氏温度 + 32
        double fahrenheit = (9.0 / 5) * celsius + 32;
        
        // 显示结果
        System.out.println(celsius + " Celsius is " + fahrenheit + " Fahrenheit");
    }
}
