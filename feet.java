import java.util.Scanner;

public class feet {
    public static void main(String[] args) {
        // 创建Scanner对象用于读取控制台输入
        Scanner input = new Scanner(System.in);
        
        // 提示用户输入英尺数
        System.out.print("Enter a value for feet: ");
        double feet = input.nextDouble();
        
        // 将英尺转换为米（1英尺 = 0.305米）
        double meters = feet * 0.305;
        
        // 显示结果
        System.out.println(feet + " feet is " + meters + " meters");
    }
}
